package Languages.English.Adapter

import AI.Facts.Fact
import Languages.English.LanguageException
import Languages.English.Phrases.*
import Languages.English.Words.Link_Conjunctive
import Languages.English.Words.Word_Wrapper
import Languages.English.Words.create_word
import org.json.JSONObject
import java.io.FileReader

class English_Adapter {

    //Variable

    private val modules_list = load_Element_modules()

    //parsing

    private fun to_words(phrase: String): Array<Word_Wrapper> {
        val result = ArrayList<Word_Wrapper>()
        phrase.split(" ").forEach {
            if (it.contains("'")) {

            } else {
                result.add(create_word(it))
            }
        }
        return result.toTypedArray()
    }

    private fun load_Element_modules(): Array<Module> = JSONObject(FileReader("E:\\Projects\\Barney\\Barney\\src\\Languages\\English\\Resources\\LanguageElements.json").readText()).getModuleArray<Module>("modules") as Array<Module>

    private fun parse(text: String): Modulation? = parse(to_words(text))

    private fun parse(words: Array<Word_Wrapper>, word_start_index: Int = 0, module_start_index: Int = 0, parsable: Boolean = true, allowed: Array<out Base_Module>? = null, forbidden: Array<out Base_Module>? = null): Modulation? {
        if (module_start_index == modules_list.size || word_start_index == words.size) return null
        var module_index = module_start_index
        while (module_index < modules_list.size) {
            val module = modules_list[module_index]
            var word_index = word_start_index
            if (!((allowed == null && forbidden == null) || (allowed != null && allowed.contains(module)) || (forbidden != null && !forbidden.contains(module)))) {

            } else if (module is Word_Module) {
                val word = words[word_index]
                if (module.match(word)) {
                    return module.to_modulation(word,create_link(words,word_index))
                }
            } else if (!parsable) {

            } else if (module is Multi_Module) {
                val modulated_elements = ArrayList<Modulation>()
                var element_index = 0
                element_loop@ while (element_index < module.elements.size && word_index < words.size) {
                    val element = module.elements[element_index]
                    val word = parse(words, word_index, module_index + 1, element.parsable,if(element is Element_Multi_Module)element.allowed else null,if(element is Element_Multi_Module)element.forbidden else null)
                    if (word == null) {
                        return null
                    } else if (element.match(word)) {
                        modulated_elements.add(word)
                        if (element_index == module.elements.lastIndex || (word_index == words.lastIndex && module.elements.has_mandatory(element_index))) {
                            return module.to_modulation(modulated_elements.toTypedArray(), if(element.linkable)create_link(words, word_index + word.length,word)else null)
                        }
                        element_index++
                        word_index += word.length
                    } else if (!element.mandatory) {
                        if (element_index == module.elements.lastIndex) {
                            return module.to_modulation(modulated_elements.toTypedArray(), if(element.linkable)create_link(words, word_index + word.length,word)else null)
                        }
                        element_index++
                    } else {
                        if (module_index == modules_list.lastIndex) return word
                        break@element_loop
                    }
                }
            }
            module_index++
        }
        return null
    }

    private fun create_link(words: Array<Word_Wrapper>, word_index: Int,previous_word:Modulation? = null): Modulated_Link? {
        if (word_index == words.lastIndex) return null
        val conjunctive = words[word_index + (previous_word?.length ?: 1)]
        if (conjunctive.contains(Link_Conjunctive::class.java)) {
            val target = parse(words, word_index + 2)
            if((previous_word != null && target != null && previous_word.Linkable_To(target)) || (target != null && previous_word == null)) {
                return Modulated_Link(conjunctive.get_(), target)
            }
        }
        return null
    }

    fun to_phrase(phrase: String): Phrase {
        val result = parse(phrase)
        if (result == null)
            throw LanguageException("Failed To Parse")
        else if (result is Modulated_Phrase)
            return result.To_EnglishElement() as Phrase
        else throw LanguageException("Not A Complete Phrase")
    }

    fun to_fact(phrase: String): Fact {
        TODO("not implemented")
    }

    // Experimental Function

    fun exp() {
        val a = parse("if sam loves sandy then i love emma")
        println(a == null)
    }

    private fun Array<Base_Module>.contains(module: Base_Module): Boolean = any { it.match(module) }
}