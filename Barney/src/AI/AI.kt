package AI

import AI.Facts.Fact

class FactList<T : Fact> : ArrayList<T>() {
    override fun add(element: T): Boolean {
        return if (!contains(element)) super.add(element) else false
    }

    override fun contains(element: T): Boolean {
        forEach { if (it.same(element)) return true }
        return false
    }

    fun <T : Fact> get_(fact: Fact): T {
        forEach { if (it.same(fact)) return it as T }
        throw AI_Exception("Not Found Fact In The FactList")
    }

    fun add_fact_array(facts: Array<Fact>) {
        facts.forEach {
            add(it as T)
        }
    }
}
class AI_Exception(val msg: String) : Exception() {
    override val message: String?
        get() = msg
}