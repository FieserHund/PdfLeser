package de.pdfleser.app

/** Ein Absatz oder eine Abbildung aus dem PDF – die Grundeinheit des Fließtexts. */
sealed class Block {
    abstract val pdfPage: Int
}

/**
 * Ein besonders gesetzter Zeichenbereich im Absatz.
 * [kind]: 0 = hochgestellter Quellenverweis (antippbar), 1 = nur hochgestellt (z. B. Ca²⁺, ¹³C, cm³),
 * 2 = tiefgestellt (z. B. H₂O), 3 = Quellenverweis im Fließtext wie „[12]“ (antippbar, nicht hochgestellt).
 */
data class Ref(val start: Int, val end: Int, val marker: String, val kind: Int = KIND_CITE) {
    val cite: Boolean get() = kind == KIND_CITE || kind == KIND_INLINE
    val sup: Boolean get() = kind == KIND_CITE || kind == KIND_SUP
    val sub: Boolean get() = kind == KIND_SUB

    companion object {
        const val KIND_CITE = 0
        const val KIND_SUP = 1
        const val KIND_SUB = 2
        const val KIND_INLINE = 3
    }
}

/** Eine Fußnote vom Seitenende (Quelle, Zitat, Anmerkung). */
data class Footnote(val pdfPage: Int, val marker: String, val text: String)

data class TextBlock(
    val text: String,
    val heading: Boolean,
    /** true, wenn dieser Absatz die Fortsetzung des letzten Absatzes der Vorseite sein kann. */
    val joinPrev: Boolean,
    override val pdfPage: Int,
    /** Fußnote/Bildunterschrift (kleinere Schrift am Seitenende) */
    val note: Boolean = false,
    /** letzte Zeile reicht bis zum rechten Rand → Absatz läuft vermutlich auf der nächsten Seite weiter */
    val openEnd: Boolean = false,
    /** hochgestellte Quellenverweise in diesem Absatz */
    val refs: List<Ref> = emptyList(),
    /**
     * Läuft der Absatz über PDF-Seitengrenzen, steht hier, wo die nächsten Seiten im Text beginnen:
     * abwechselnd PDF-Seite und Zeichenposition [Seite, Zeichen, Seite, Zeichen, …].
     */
    val cont: List<Int> = emptyList()
) : Block() {
    /** Auf welcher PDF-Seite steht das Zeichen [char] dieses Absatzes? */
    fun pageAt(char: Int): Int {
        var p = pdfPage
        var k = 0
        while (k + 1 < cont.size) {
            if (char >= cont[k + 1]) p = cont[k] else break
            k += 2
        }
        return p
    }
}

/** Abbildung als Ausschnitt einer PDF-Seite (relative Koordinaten 0..1). */
data class ImageBlock(
    override val pdfPage: Int,
    val l: Float,
    val t: Float,
    val r: Float,
    val b: Float,
    /** Breite / Höhe */
    val aspect: Float
) : Block()

/** Leseposition: Block-Index + Zeichen-Offset im Block. */
data class Pos(val block: Int, val char: Int) : Comparable<Pos> {
    override fun compareTo(other: Pos): Int =
        if (block != other.block) block.compareTo(other.block) else char.compareTo(other.char)

    override fun toString(): String = "$block:$char"

    companion object {
        fun parse(s: String?): Pos {
            if (s == null) return Pos(0, 0)
            val p = s.split(':')
            return Pos(p.getOrNull(0)?.toIntOrNull() ?: 0, p.getOrNull(1)?.toIntOrNull() ?: 0)
        }
    }
}

sealed class Frag {
    abstract val block: Int
    abstract val y: Float
}

/**
 * Zeilen [startLine..endLine] des Layouts von Block [block], gezeichnet ab y.
 * [startChar]/[endChar] sind derselbe Bereich als Zeichenpositionen. Gezeichnet wird nach ihnen:
 * So fehlt auch dann kein Wort, wenn ein Gerät die Zeilen minimal anders umbricht.
 */
data class TextFrag(
    override val block: Int,
    val startLine: Int,
    val endLine: Int,
    override val y: Float,
    val startChar: Int = -1,
    val endChar: Int = -1
) : Frag()

data class ImageFrag(override val block: Int, override val y: Float, val x: Float, val w: Float, val h: Float) : Frag()

data class Page(val frags: List<Frag>, val start: Pos)

/** Aktuelle Textauswahl: Block, Zeichenbereich, Text und der Satz, in dem sie steht. */
data class Selection(val block: Int, val start: Int, val end: Int, val text: String, val context: String)

data class TextRange(val block: Int, val start: Int, val end: Int)

data class TocEntry(val title: String, val pdfPage: Int, val level: Int)

/** Ergebnis einer Paginierung: Seiten + genau der Block-Stand, auf dem sie beruhen. */
class PageSet(
    val pages: List<Page>,
    val blocks: List<Block>,
    val spec: LayoutSpec?,
    val complete: Boolean,
    /** true = komplett neu umbrochen (gleiche Einstellungen): Anzeige bleibt an derselben Textstelle. */
    val relayout: Boolean = false
) {
    companion object {
        val EMPTY = PageSet(emptyList(), emptyList(), null, false)
    }
}

/** Die PDF-Seite einer Leseposition – auch mitten in einem Absatz, der über zwei Seiten läuft. */
fun pdfPageAt(blocks: List<Block>, pos: Pos): Int {
    val b = blocks.getOrNull(pos.block) ?: return blocks.lastOrNull()?.pdfPage ?: 0
    return if (b is TextBlock) b.pageAt(pos.char) else b.pdfPage
}

/**
 * Wo im Lesetext beginnt die PDF-Seite [page]? Läuft ein Absatz von der Vorseite herüber, ist das
 * die Stelle mitten in diesem Absatz – nicht erst der nächste Absatz, der auf der Seite beginnt.
 * Null, wenn diese Seite (noch) nicht aufbereitet ist.
 */
fun posOfPdfPage(blocks: List<Block>, page: Int): Pos? {
    for ((i, b) in blocks.withIndex()) {
        if (b.pdfPage >= page) return Pos(i, 0)
        if (b is TextBlock) {
            var k = 0
            while (k + 1 < b.cont.size) {
                if (b.cont[k] >= page) return Pos(i, b.cont[k + 1].coerceIn(0, b.text.length))
                k += 2
            }
        }
    }
    return null
}

/**
 * Steht jeder sichtbare Absatz vollständig und lückenlos auf den Seiten? Liefert den ersten Block,
 * bei dem etwas fehlt, oder -1. Wird nach jedem Umbruch geprüft – fehlt etwas, wird neu umbrochen.
 */
fun findCoverageGap(pages: List<Page>, blocks: List<Block>, showNotes: Boolean): Int {
    fun visible(i: Int): Boolean = when (val b = blocks.getOrNull(i)) {
        is TextBlock -> b.text.isNotEmpty() && !(b.note && !showNotes)
        is ImageBlock -> true
        null -> false
    }
    fun complete(i: Int, end: Int): Boolean = when (val b = blocks.getOrNull(i)) {
        is TextBlock -> end >= b.text.length
        else -> true
    }
    var cur = -1
    var curEnd = 0
    for (p in pages) {
        for (f in p.frags) {
            val b = f.block
            if (b == cur) {
                if (f !is TextFrag || f.startChar < 0) return b
                if (f.startChar != curEnd) return b
                curEnd = f.endChar
                continue
            }
            if (b < cur || b >= blocks.size) return maxOf(0, minOf(b, blocks.size - 1))
            if (cur >= 0 && !complete(cur, curEnd)) return cur
            for (k in (cur + 1) until b) if (visible(k)) return k
            cur = b
            if (f is TextFrag) {
                if (f.startChar != 0) return b
                curEnd = f.endChar
            } else {
                curEnd = 0
            }
        }
    }
    if (cur >= 0 && !complete(cur, curEnd)) return cur
    for (k in (cur + 1) until blocks.size) if (visible(k)) return k
    return -1
}

fun pageIndexOf(pages: List<Page>, pos: Pos): Int {
    if (pages.isEmpty()) return 0
    var lo = 0
    var hi = pages.size - 1
    while (lo < hi) {
        val mid = (lo + hi + 1) / 2
        if (pages[mid].start <= pos) lo = mid else hi = mid - 1
    }
    return lo
}
