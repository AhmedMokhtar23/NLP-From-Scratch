package AI.Memory

import AI.FactList
import AI.Facts.Fact
import AI.Facts.Noun_Fact
import Languages.English.Words.Noun

abstract class Memory

class LongTerm_Memory : Memory(){
    val Nouns = FactList<Noun_Fact>()
    init {

    }
}
class ShortTerm_Memory : Memory(){
    val Nouns = FactList<Noun_Fact>()
}

abstract class Memory_Block<in T : Fact>{
    abstract fun match(fact : T) : Float
}

class Noun_Memory(val noun : Noun) : Memory_Block<Noun_Fact>(){
    override fun match(fact: Noun_Fact): Float {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }
}

class Memory_List<T : Memory_Block<Fact>>{

}