package AI.Facts

import AI.FactList
import Languages.English.Words.Verb

class Verb_Fact(word: Verb ) : Word_Fact(word) {

    val nouns = FactLinkList<Verb_To_Noun>()
    val verbs = FactLinkList<Verb_To_Adjective>()

    override fun <T : Fact> copy(path: FactList<Fact>): T {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }

    override fun match(fact: Fact): Float {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }
}

class Verb_To_Noun(verb: Verb_Fact, noun: Noun_Fact) : Fact_Link<Verb_Fact, Noun_Fact>(verb, noun) {
    enum class Verb_To_Noun_Direction_Enum {done_to, done_by ,unknown}
    var direction = Verb_To_Noun_Direction_Enum.unknown
}
class Verb_To_Adjective(verb:Verb_Fact,adjective:Adjective_Fact) : Fact_Link<Verb_Fact,Adjective_Fact>(verb,adjective){
    var timline = TimeLine_Enum.unknown
}