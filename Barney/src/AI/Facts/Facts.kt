package AI.Facts

import AI.FactList
import Languages.English.Words.Word
import java.util.*

abstract class Fact() {
    abstract fun <T : Fact> copy(path: FactList<Fact> = FactList<Fact>()): T
    abstract fun match(fact: Fact): Float
    abstract fun same(fact: Fact): Boolean
}

abstract class Word_Fact(val word: Word) : Fact() {
    override fun same(fact: Fact): Boolean = if (fact.javaClass == this.javaClass && fact is Word_Fact) word.javaClass == fact.word.javaClass && word.word == fact.word.word else false
}

enum class TimeLine_Enum {
    past, continuous_past, continuous_past_finished, past_finished,
    past_to_near_future, past_to_future, near_past_to_present,
    present, continuous_present, near_future, future, unknown
}

abstract class Fact_Link<out T : Fact, out Y : Fact>(val source: T, val target: Y)

abstract class Homogeneous_Link<out T:Fact>(source: T,target: T) : Fact_Link<T,T>(source,target){
    enum class Homogeneous_Link_Enum {and, or, unknown }
    var link = Homogeneous_Link_Enum.unknown
}

abstract class Sequence_Link<out T:Fact,out Y:Fact>(source: T,target: Y) : Fact_Link<T,Y>(source,target){
    enum class Sequence_Link_Enum {then, after, before, unknown }
    var link = Sequence_Link_Enum.unknown
    var period : Date? = null
}


class FactLinkList<T:Fact_Link<Fact,Fact>>() : ArrayList<T>()