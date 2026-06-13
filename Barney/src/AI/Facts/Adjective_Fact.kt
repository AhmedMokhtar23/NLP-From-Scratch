package AI.Facts

import AI.FactList
import Languages.English.Words.Adjective 

class Adjective_Fact(word: Adjective ) : Word_Fact(word) {

    val nouns = FactLinkList<Adjective_To_Noun>()
    val verbs = FactLinkList<Adjective_To_Verb>()

    override fun <T : Fact> copy(path: FactList<Fact>): T {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }

    override fun match(fact: Fact): Float {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }
}

class Adjective_To_Noun(adjective: Adjective_Fact,noun:Noun_Fact) : Fact_Link<Adjective_Fact,Noun_Fact>(adjective,noun){
    var timeline = TimeLine_Enum.unknown
}
class Adjective_To_Verb(adjective: Adjective_Fact,verb:Verb_Fact) : Fact_Link<Adjective_Fact,Verb_Fact>(adjective,verb){
    var timeline = TimeLine_Enum.unknown
}
class Adjective_To_Adjective(adjective_1: Adjective_Fact,adjective_2: Adjective_Fact) : Homogeneous_Link<Adjective_Fact>(adjective_1,adjective_2)