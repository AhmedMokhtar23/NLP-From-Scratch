package Languages.English.Phrases

import Languages.English.Words.Link_Conjunctive
import Languages.English.Words.Word

abstract internal class Modulation(length: Int, var link: Modulated_Link?) {
    private val len = length
    val length: Int get() = len + (link?.length ?: 0)
    abstract fun To_EnglishElement(): English_Element
    abstract fun Linkable_To(modulation: Modulation): Boolean
}

internal class Modulated_Word(val word: Word, val word_type: Class<out Word>, link: Modulated_Link?) : Modulation(1, link) {
    override fun To_EnglishElement(): English_Element {
        TODO("not implemented")
    }

    override fun Linkable_To(modulation: Modulation): Boolean = modulation is Modulated_Word || (modulation is Modulated_SubPhrase && word_type.isAssignableFrom(modulation.word_type))
}

internal class Modulated_SubPhrase(val word_type: Class<out Word>, val subphrase_type: Class<out SubPhrase>, val elements: Array<Modulation>, link: Modulated_Link?) : Modulation(elements.modulation_length(), link) {
    override fun To_EnglishElement(): English_Element {
        TODO("not implemented")
    }

    override fun Linkable_To(modulation: Modulation): Boolean = modulation is Modulated_SubPhrase || (modulation is Modulated_Word && word_type.isAssignableFrom(modulation.word_type))

}

internal class Modulated_Phrase(val phrase_type: Class<out Phrase>, val elements: Array<Modulation>, link: Modulated_Link?) : Modulation(elements.modulation_length(), link) {
    override fun To_EnglishElement(): English_Element {
        TODO("not implemented")
    }

    override fun Linkable_To(modulation: Modulation): Boolean = modulation is Modulated_Phrase
}

internal class Modulated_Link(val conjunctive: Link_Conjunctive, val target: Modulation) {
    val length: Int = target.length + 1
}

private fun Array<Modulation>.modulation_length(): Int {
    var result = 0
    forEach {
        when (it) {
            is Modulated_Word -> result++
            is Modulated_SubPhrase -> result += it.elements.modulation_length()
            is Modulated_Phrase -> result += it.elements.modulation_length()
        }
    }
    return result
}