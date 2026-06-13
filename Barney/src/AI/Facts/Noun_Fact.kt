package AI.Facts

import AI.FactList
import Languages.English.Words.Noun

class Noun_Fact(word: Noun) : Word_Fact(word) {

    val verbs = FactLinkList<Noun_To_Verb>()
    val adjectives = FactLinkList<Noun_To_Adjective>()

    override fun <T : Fact> copy(path: FactList<Fact>): T {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }

    override fun match(fact: Fact): Float {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }
}

class Noun_To_Adjective(noun: Noun_Fact, adjective: Adjective_Fact) : Fact_Link<Noun_Fact, Adjective_Fact>(noun, adjective) {
    var timeline = TimeLine_Enum.unknown
}

class Noun_To_Verb(noun: Noun_Fact, verb: Verb_Fact) : Fact_Link<Noun_Fact, Verb_Fact>(noun, verb) {
    var timeline = TimeLine_Enum.unknown

    enum class Noun_To_Verb_Direction_Enum {noun_do, done_to_noun, unknown }

    var direction = Noun_To_Verb_Direction_Enum.unknown
}

class Noun_To_Noun(noun_1: Noun_Fact, noun_2: Noun_Fact) : Homogeneous_Link<Noun_Fact>(noun_1, noun_2)