package Languages.English.Words

import Languages.English.Database.English_Database
import Languages.English.LanguageException

open class Word(val word: String)

class Identifier(word: String) : Word(word)

open class Noun(word: String) : Word(word)

open class Noun_Pronoun(word: String, val conjugation: Pronoun_Conjugation_Enum) : Noun(word) {
    enum class Pronoun_Conjugation_Enum {doer, done, possessor_pre, possessor_pos }
    fun conjugate(conjugation_out: Pronoun_Conjugation_Enum) = if (conjugation_out != conjugation) English_Database().execute_result("SELECT $conjugation_out FROM dictionary_conjugation_pronoun WHERE $conjugation = '$word';").get<String?>(0, 0) else word
}

open class Noun_Pronoun_Doer (word: String) : Noun_Pronoun(word, Pronoun_Conjugation_Enum.doer)
class Noun_Pronoun_Done (word: String) : Noun_Pronoun(word, Pronoun_Conjugation_Enum.done)
class Noun_Pronoun_PossessorPre (word: String) : Noun_Pronoun(word, Pronoun_Conjugation_Enum.possessor_pre)
class Noun_Pronoun_PossessorPos (word: String) : Noun_Pronoun(word, Pronoun_Conjugation_Enum.possessor_pos)

open class Noun_Person (word: String, val gender_Enum: Gender_Enum) : Noun(word) {
    enum class Gender_Enum {male, female }
}

class Noun_Person_Male (word: String) : Noun_Person (word, Gender_Enum.male)
class Noun_Person_Female (word: String) : Noun_Person (word, Gender_Enum.female)

abstract class Verb (word: String, val type: Verb_Type_Enum, val tense: Verb_Tense_Conjugation_Enum) : Word(word) {
    enum class Verb_Type_Enum {verb_to_be, verb_go, verb_possession, verb_say, verb_general }
    enum class Verb_Tense_Conjugation_Enum {present_simple, present_continous, past_simple, past_participle, infinitive }
    enum class Verb_Infinitive_conjugation {doer, done, doable, dofull, doless }

    fun conjugate(tense_out: Verb_Tense_Conjugation_Enum, pronoun: String) = if (tense_out != tense) English_Database().execute_result("SELECT $tense_out FROM dictionary_conjugation_verb WHERE $tense = '$word' AND pronoun = '$pronoun';").get<String?>(0, 0) else word
    fun conjugate_infinitive(conjugation_out: Verb_Infinitive_conjugation) = English_Database().execute_result("SELECT $conjugation_out FROM dictionary_conjugation_infinitive_adjective WHERE infinitive = '${conjugate(Verb_Tense_Conjugation_Enum.infinitive, "he") ?: ""}';").get<String?>(0, 0)
}

open class Verb_ToBe (word: String, tense: Verb_Tense_Conjugation_Enum) : Verb (word, Verb_Type_Enum.verb_to_be, tense)
class Verb_ToBe_PresentSimple (word: String) : Verb_ToBe (word, Verb_Tense_Conjugation_Enum.present_simple)
class Verb_ToBe_PresentContinous (word: String) : Verb_ToBe (word, Verb_Tense_Conjugation_Enum.present_continous)
class Verb_ToBe_PastSimple (word: String) : Verb_ToBe (word, Verb_Tense_Conjugation_Enum.past_simple)
class Verb_ToBe_PastParticiple (word: String) : Verb_ToBe (word, Verb_Tense_Conjugation_Enum.past_participle)
class Verb_ToBe_Infinitive (word: String) : Verb_ToBe (word, Verb_Tense_Conjugation_Enum.infinitive)

open class Verb_Go (word: String, tense: Verb_Tense_Conjugation_Enum) : Verb (word, Verb_Type_Enum.verb_go, tense)
class Verb_Go_PresentSimple (word: String) : Verb_Go (word, Verb_Tense_Conjugation_Enum.present_simple)
class Verb_Go_PresentContinous (word: String) : Verb_Go (word, Verb_Tense_Conjugation_Enum.present_continous)
class Verb_Go_PastSimple (word: String) : Verb_Go (word, Verb_Tense_Conjugation_Enum.past_simple)
class Verb_Go_PastParticiple (word: String) : Verb_Go (word, Verb_Tense_Conjugation_Enum.past_participle)
class Verb_Go_Infinitive (word: String) : Verb_Go (word, Verb_Tense_Conjugation_Enum.infinitive)

open class Verb_Possession (word: String, tense: Verb_Tense_Conjugation_Enum) : Verb (word, Verb_Type_Enum.verb_possession, tense)
class Verb_Possession_PresentSimple (word: String) : Verb_Possession (word, Verb_Tense_Conjugation_Enum.present_simple)
class Verb_Possession_PresentContinous (word: String) : Verb_Possession (word, Verb_Tense_Conjugation_Enum.present_continous)
class Verb_Possession_PastSimple (word: String) : Verb_Possession (word, Verb_Tense_Conjugation_Enum.past_simple)
class Verb_Possession_PastParticiple (word: String) : Verb_Possession (word, Verb_Tense_Conjugation_Enum.past_participle)
class Verb_Possession_Infinitive (word: String) : Verb_Possession (word, Verb_Tense_Conjugation_Enum.infinitive)

open class Verb_Say (word: String, tense: Verb_Tense_Conjugation_Enum) : Verb (word, Verb_Type_Enum.verb_say, tense)
class Verb_Say_PresentSimple (word: String) : Verb_Say (word, Verb_Tense_Conjugation_Enum.present_simple)
class Verb_Say_PresentContinuous (word: String) : Verb_Say (word, Verb_Tense_Conjugation_Enum.present_continous)
class Verb_Say_PastSimple (word: String) : Verb_Say (word, Verb_Tense_Conjugation_Enum.past_simple)
class Verb_Say_PastParticiple (word: String) : Verb_Say (word, Verb_Tense_Conjugation_Enum.past_participle)
class Verb_Say_Infinitive (word: String) : Verb_Say (word, Verb_Tense_Conjugation_Enum.infinitive)

open class Verb_General (word: String, tense: Verb_Tense_Conjugation_Enum) : Verb (word, Verb_Type_Enum.verb_general, tense)
class Verb_General_PresentSimple (word: String) : Verb_General (word, Verb_Tense_Conjugation_Enum.present_simple)
class Verb_General_PresentContinous (word: String) : Verb_General (word, Verb_Tense_Conjugation_Enum.present_continous)
class Verb_General_PastSimple (word: String) : Verb_General (word, Verb_Tense_Conjugation_Enum.past_simple)
class Verb_General_PastParticiple (word: String) : Verb_General (word, Verb_Tense_Conjugation_Enum.past_participle)
class Verb_General_Infinitive (word: String) : Verb_General (word, Verb_Tense_Conjugation_Enum.infinitive)

abstract class Adjective (word: String, val conjugation: Adjective_Conjugation_Enum, val negated: Boolean) : Word(word) {
    enum class Adjective_Conjugation_Enum {adjective, comperative, superlative, adverb }

    fun conjugate(conjugation_out: Adjective_Conjugation_Enum) = if (conjugation_out != conjugation) English_Database().execute_result("SELECT $conjugation_out FROM dictionary_conjugation_adjective WHERE $conjugation = '$word';").get<String?>(0, 0) else word
}

class Adjective_Adjective (word: String, negated: Boolean) : Adjective (word, Adjective_Conjugation_Enum.adjective, negated)
class Adjective_Comparative (word: String, negated: Boolean) : Adjective (word, Adjective_Conjugation_Enum.comperative, negated)
class Adjective_Superlative (word: String, negated: Boolean) : Adjective (word, Adjective_Conjugation_Enum.superlative, negated)
class Adjective_Adverb (word: String, negated: Boolean) : Adjective (word, Adjective_Conjugation_Enum.superlative, negated)

abstract class Link (word: String) : Word(word)
class Link_Preposition (word: String) : Link (word)
class Link_Conjunctive (word: String) : Link (word)

class WildCard(word:String) : Word(word)

fun create_word(word: String): Word_Wrapper  {
    val result = ArrayList<Word>()
    val database = English_Database()
    var table = database.execute_result("SELECT noun,verb,adjective,link,identifier,wildcard FROM word WHERE word = '$word'")
    if (table.isNotEmoty) {
        val noun = table.get<Boolean>(0, "noun") ?: false
        val verb = table.get<Boolean>(0, "verb") ?: false
        val adjective = table.get<Boolean>(0, "adjective") ?: false
        val link = table.get<Boolean>(0, "link") ?: false
        val identifier = table.get<Boolean>(0, "identifier") ?: false
        val wildcard = table.get<Boolean>(0,"wildcard") ?: false
        if(wildcard){
            result.add(WildCard(word))
        }else {
            if (identifier) {
                result.add(Identifier(word))
                return Word_Wrapper (result.toTypedArray())
            }
            if (noun) {
                table = database.execute_result("SELECT pronoun,person FROM noun WHERE word = '$word';")
                if (table.isNotEmoty) {
                    val pronoun = table.get<Boolean>(0, "pronoun") ?: false
                    val person = table.get<Boolean>(0, "person") ?: false
                    if (!pronoun && !person) {
                        print("noun_")
                        result.add(Noun(word))
                    } else if (pronoun) {
                        table = database.execute_result("SELECT doer,done,possessor_pre,possessor_pos FROM pronoun WHERE word = '$word';")
                        if (table.isNotEmoty) {
                            val doer = table.get<Boolean>(0, "doer") ?: false
                            val done = table.get<Boolean>(0, "done") ?: false
                            val possessor_pre = table.get<Boolean>(0, "possessor_pre") ?: false
                            val possessor_pos = table.get<Boolean>(0, "possessor_pos") ?: false
                            if (doer) {
                                result.add(Noun_Pronoun_Doer (word))
                            }
                            if (done) {
                                result.add(Noun_Pronoun_Done (word))
                            }
                            if (possessor_pos) {
                                result.add(Noun_Pronoun_PossessorPos (word))
                            }
                            if (possessor_pre) {
                                result.add(Noun_Pronoun_PossessorPre (word))
                            }
                        }
                    } else if (person) {
                        table = database.execute_result("SELECT male,female FROM person WHERE word='$word';")
                        if (table.isNotEmoty) {
                            val male = table.get<Boolean>(0, "male") ?: false
                            val female = table.get<Boolean>(0, "female") ?: false
                            if (male) result.add(Noun_Person_Male (word))
                            if (female) result.add(Noun_Person_Female (word))
                        }
                    }
                }
            }
            if (verb) {
                table = database.execute_result("SELECT infinitive,present_simple,present_continous,past_simple,past_participle,verb_to_be,verb_possession,verb_go,verb_say FROM verb WHERE word = '$word';")
                if (table.isNotEmoty) {
                    val infinitive = table.get<Boolean>(0, "infinitive") ?: false
                    val present_simple = table.get<Boolean>(0, "present_simple") ?: false
                    val present_continous = table.get<Boolean>(0, "present_continous") ?: false
                    val past_simple = table.get<Boolean>(0, "past_simple") ?: false
                    val past_participle = table.get<Boolean>(0, "past_participle") ?: false
                    val verb_to_be = table.get<Boolean>(0, "verb_to_be") ?: false
                    val verb_possession = table.get<Boolean>(0, "verb_possession") ?: false
                    val verb_go = table.get<Boolean>(0, "verb_go") ?: false
                    val verb_say = table.get<Boolean>(0, "verb_say") ?: false
                    if (!(verb_go || verb_possession || verb_say || verb_to_be)) {
                        if (present_simple) result.add(Verb_General_PresentSimple (word))
                        if (present_continous) result.add(Verb_General_PresentContinous (word))
                        if (past_simple) result.add(Verb_General_PastSimple (word))
                        if (past_participle) result.add(Verb_General_PastParticiple (word))
                        if (infinitive) result.add(Verb_General_Infinitive (word))
                    } else if (verb_go) {
                        if (present_simple) result.add(Verb_Go_PresentSimple (word))
                        if (present_continous) result.add(Verb_Go_PresentContinous (word))
                        if (past_simple) result.add(Verb_Go_PastSimple (word))
                        if (past_participle) result.add(Verb_Go_PastParticiple (word))
                        if (infinitive) result.add(Verb_Go_Infinitive (word))
                    } else if (verb_possession) {
                        if (present_simple) result.add(Verb_Possession_PresentSimple (word))
                        if (present_continous) result.add(Verb_Possession_PresentContinous (word))
                        if (past_simple) result.add(Verb_Possession_PastSimple (word))
                        if (past_participle) result.add(Verb_Possession_PastParticiple (word))
                        if (infinitive) result.add(Verb_Possession_Infinitive (word))
                    } else if (verb_say) {
                        if (present_simple) result.add(Verb_Say_PresentSimple (word))
                        if (present_continous) result.add(Verb_Say_PresentContinuous (word))
                        if (past_simple) result.add(Verb_Say_PastSimple (word))
                        if (past_participle) result.add(Verb_Say_PastParticiple (word))
                        if (infinitive) result.add(Verb_Say_Infinitive (word))
                    } else if (verb_to_be) {
                        if (present_simple) result.add(Verb_ToBe_PresentSimple (word))
                        if (present_continous) result.add(Verb_ToBe_PresentContinous (word))
                        if (past_simple) result.add(Verb_ToBe_PastSimple (word))
                        if (past_participle) result.add(Verb_ToBe_PastParticiple (word))
                        if (infinitive) result.add(Verb_ToBe_Infinitive (word))
                    }
                }
            }
            if (adjective) {
                table = database.execute_result("SELECT adjective,negated,comparative,superlative,adverb FROM adjective WHERE word = '$word';")
                if (table.isNotEmoty) {
                    val adjective_ = table.get<Boolean>(0, "adjective") ?: false
                    val comparative = table.get<Boolean>(0, "comparative") ?: false
                    val superlative = table.get<Boolean>(0, "superlative") ?: false
                    val adverb = table.get<Boolean>(0, "adverb") ?: false
                    val negated = table.get<Boolean>(0, "negated") ?: false
                    if (adjective_) result.add(Adjective_Adjective (word, negated))
                    if (comparative) result.add(Adjective_Comparative (word, negated))
                    if (superlative) result.add(Adjective_Superlative (word, negated))
                    if (adverb) result.add(Adjective_Adverb (word, negated))
                }
            }
            if (link) {
                table = database.execute_result("SELECT preposition,conjenctive FROM link WHERE word = '$word';")
                if (table.isNotEmoty) {
                    val preposition = table.get<Boolean>(0, "preposition") ?: false
                    val conjenctive = table.get<Boolean>(0, "conjenctive") ?: false
                    if (preposition) result.add(Link_Preposition (word))
                    if (conjenctive) result.add(Link_Conjunctive (word))
                }
            }
        }
    }
    return Word_Wrapper (result.toTypedArray())
}

class Word_Wrapper (val words: Array<Word>) {
    val word = if(words.isNotEmpty())words[0].word else ""
    fun is_null() = words.isEmpty()
    fun contains(t: Class<out Word>): Boolean {
        words.forEach {
            if (t.isAssignableFrom(it.javaClass) && it.javaClass != Word::javaClass) return true
        }
        return false
    }

    inline fun <reified T: Word>get_(): T {
        words.forEach { if (T::class.java.isAssignableFrom(it.javaClass) && it.javaClass != Word::class.java) return it as T }
        throw LanguageException("The Word Doesn't Contain ${T::class.java.name}")
    }
    fun get_(type : Class<out Word>): Word {
        words.forEach { if(type.isAssignableFrom(it.javaClass))return it }
        throw LanguageException("The Word Doesn't Contain ${type.name}")
    }
}
