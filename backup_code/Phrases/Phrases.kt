import Words.*

open class Phrase_Class()
class Phrase_Verbal_CLass(phrase: Modulated_Phrase) : Phrase_Class() {
    val noun_doer: Sub_Phrase_Noun_Class
    val verb: Sub_Phrase_Verb_Class
    val noun_done_1: Sub_Phrase_Noun_Class?
    val noun_done_2: Sub_Phrase_Noun_Class?
    val adverb: Sub_Phrase_Adjective_Adverb_Class?

    init {
        var i = 0
        var tmp: Modulated_Sub_Phrase = phrase.elements[i]
        noun_doer = when (tmp.type) {
            Sub_Phrase_Noun_One_Class::class.java -> Sub_Phrase_Noun_One_Class(tmp)
            else -> Sub_Phrase_Noun_Class()
        }
        i++
        tmp = phrase.elements[i]
        verb = when (tmp.type) {
            Sub_Phrase_Verb_One_Class::class.java -> Sub_Phrase_Verb_One_Class(tmp)
            else -> Sub_Phrase_Verb_Class()
        }
        i++
        if (i < phrase.elements.size) {
            tmp = phrase.elements[i]
            if (Sub_Phrase_Noun_Class::class.java.isAssignableFrom(tmp.type)) {
                noun_done_1 = when (tmp.type) {
                    Sub_Phrase_Noun_One_Class::class.java -> Sub_Phrase_Noun_One_Class(tmp)
                    else -> Sub_Phrase_Noun_Class()
                }
                i++
            }else{
                noun_done_1 = null
            }
        }else{
            noun_done_1 = null
        }
        if (i < phrase.elements.size) {
            tmp = phrase.elements[i]
            if (Sub_Phrase_Noun_Class::class.java.isAssignableFrom(tmp.type)) {
                noun_done_2 = when (tmp.type) {
                    Sub_Phrase_Noun_One_Class::class.java -> Sub_Phrase_Noun_One_Class(tmp)
                    else -> Sub_Phrase_Noun_Class()
                }
                i++
            }else{
                noun_done_2 = null
            }
        }else{
            noun_done_2 = null
        }
        if (i < phrase.elements.size) {
            tmp = phrase.elements[i]
            if (Sub_Phrase_Adjective_Adverb_Class::class.java.isAssignableFrom(tmp.type)) {
                adverb = when (tmp.type) {
                    Sub_Phrase_Adjective_Adverb_One_Class::class.java -> Sub_Phrase_Adjective_Adverb_One_Class(tmp)
                    else -> Sub_Phrase_Adjective_Adverb_Class()
                }
                i++
            }else{
                adverb = null
            }
        }else{
            adverb = null
        }
    }
}

open class Sub_Phrase_Class()

open class Sub_Phrase_Noun_Class : Sub_Phrase_Class()

class Sub_Phrase_Noun_One_Class(sub_phrase: Modulated_Sub_Phrase) : Sub_Phrase_Noun_Class() {
    val identifier : Modulated_Element?
    val adjective: Modulated_Element?
    val noun: Modulated_Element
    init {
        var i = 0
        var tmp = sub_phrase.elements[i]
        if(tmp.type.isAssignableFrom(Identifier_Class::class.java)){
            identifier = Modulated_Element(tmp.type,tmp.word)
            i++
        }else{
            identifier = null
        }
        tmp = sub_phrase.elements[i]
        if(tmp.type.isAssignableFrom(Adjective_Adjective_Class::class.java)){
            adjective = Modulated_Element(tmp.type,tmp.word)
            i++
        }else{
            adjective = null
        }
        tmp = sub_phrase.elements[i]
        noun = Modulated_Element(tmp.type,tmp.word)
    }
}

open class Sub_Phrase_Verb_Class() : Sub_Phrase_Class()
class Sub_Phrase_Verb_One_Class(sub_phrase: Modulated_Sub_Phrase) : Sub_Phrase_Verb_Class()
class Sub_Phrase_Verb_NearFuture_CLass(sub_phrase: Modulated_Sub_Phrase) : Sub_Phrase_Verb_Class()

open class Sub_Phrase_Adjective_Class() : Sub_Phrase_Class()
open class Sub_Phrase_Adjective_Adjective_Class() : Sub_Phrase_Adjective_Class()
class Sub_Phrase_Adjective_Adjective_One_CLass(sub_phrase: Modulated_Sub_Phrase) : Sub_Phrase_Adjective_Adjective_Class()
open class Sub_Phrase_Adjective_Adverb_Class() : Sub_Phrase_Adjective_Class()
class Sub_Phrase_Adjective_Adverb_One_Class(sub_phrase: Modulated_Sub_Phrase) : Sub_Phrase_Adjective_Adverb_Class()


open class Element_Module(val type: Class<out Word_Class>, val word: String, val optional: Boolean)
class Element_phrase_Module(type: Class<out Word_Class>, val sub_phrase_type: Class<out Sub_Phrase_Class>, val elements: Array<Element_Module>, var taken: Int = elements.size, optional: Boolean = false) : Element_Module(type, "", optional)
class Phrase_Module(val type: Class<out Phrase_Class>, val elements: Array<Element_Module>)

class Modulated_Phrase(val type: Class<out Phrase_Class>, val elements: Array<Modulated_Sub_Phrase>)
class Modulated_Sub_Phrase(val type: Class<out Sub_Phrase_Class>, val elements: Array<Modulated_Element>)
class Modulated_Element(val type: Class<out Word_Class>, val word: Word_Class)