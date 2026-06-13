import Words.*
import java.io.FileReader

private fun Array<Element_Module>.optional(start_index: Int): Boolean {
    for (i in start_index..lastIndex) {
        if (!get(i).optional) return false
    }
    return true
}

class Language_Adapter() {

    private val phrase_modules = load_phrase_modules()
    private val element_modules = load_element_modules()

    private fun parse(module: String): Element_Module {
        val optional = module.contains("?")
        val word = if (module.contains(";")) module.substring(module.indexOf(";") + 1) else ""
        val type = when (if (module.contains("?")) module.substring(0, module.indexOf("?")) else if (module.contains(";")) module.substring(0, module.indexOf(";")) else module) {
            "Noun" -> Noun_Class::class.java
            "Verb" -> Verb_Class::class.java
            "Preposition" -> Link_Preposition_CLass::class.java
            "Adjective_adverb" -> Adjective_Adverb_CLass::class.java
            "Verb_go_presentcontinous" -> Verb_Go_PresentContinous_Class::class.java
            "Infinitive" -> Verb_General_Infinitive_Class::class.java
            "Adjective_adjective" -> Adjective_Adjective_Class::class.java
            "identifier" -> Identifier_Class::class.java
        // Keep Adding Elements Types
            else -> Word_Class::class.java
        }
        return Element_Module(type, word, optional)
    }

    private fun load_phrase_modules(): Array<Phrase_Module> {
        val lines = FileReader("E:\\Projects\\Barney\\Barney_English\\src\\Modules\\Phrases_Modules").readLines().toTypedArray()
        val result = ArrayList<Phrase_Module>()
        for (line in lines) {
            val elements = ArrayList<Element_Module>()
            val ms = line.split(",")
            val type: Class<out Phrase_Class>
            for (i in 1..ms.lastIndex) {
                elements.add(parse(ms[i]))
            }
            when (ms[0]) {
                "phrase_verbal" -> type = Phrase_Verbal_CLass::class.java
            // Keep Adding Phrases Types
                else -> type = Phrase_Class::class.java
            }
            result.add(Phrase_Module(type, elements.toTypedArray()))
        }
        return result.toTypedArray()
    }

    private fun load_element_modules(): Array<Element_phrase_Module> {
        val lines = FileReader("E:\\Projects\\Barney\\Barney_English\\src\\Modules\\Phrase_Element_Modules").readLines().toTypedArray()
        val result = ArrayList<Element_phrase_Module>()
        for (line in lines) {
            val elements = ArrayList<Element_Module>()
            val ms = line.split(",")
            val type: Class<out Word_Class>
            val sub_phrase_type: Class<out Sub_Phrase_Class>
            for (i in 1..ms.lastIndex) {
                elements.add(parse(ms[i]))
            }
            when (ms[0]) {
                "Noun" -> {
                    sub_phrase_type = Sub_Phrase_Noun_One_Class::class.java
                    type = Noun_Class::class.java
                }
                "Verb" -> {
                    sub_phrase_type = Sub_Phrase_Verb_One_Class::class.java
                    type = Verb_Class::class.java
                }
                "Verb_NearFurure" -> {
                    sub_phrase_type = Sub_Phrase_Verb_NearFuture_CLass::class.java
                    type = Verb_Class::class.java
                }
                "Adverb" -> {
                    sub_phrase_type = Sub_Phrase_Adjective_Adverb_One_Class::class.java
                    type = Adjective_Adverb_CLass::class.java
                }
            // Keep Adding Sub_Phrase Types
                else -> {
                    type = Word_Class::class.java
                    sub_phrase_type = Sub_Phrase_Class::class.java
                }
            }
            result.add(Element_phrase_Module(type, sub_phrase_type, elements.toTypedArray()))
        }
        return result.toTypedArray()
    }

    private fun Array<Word_Class>.contains(t: Class<out Word_Class>): Boolean {
        forEach {
            if (t.isAssignableFrom(it.javaClass) && it.javaClass != Word_Class::class.java) return true
        }
        return false
    }

    private fun Array<Word_Class>.get_(t:Class<out Word_Class>) : Word_Class?{
        forEach { if(t.isAssignableFrom(it.javaClass) && it.javaClass != Word_Class::class.java)return it }
        return null
    }

    fun create_phrase(phrase: String): Phrase_Class? {

        class pares_element_response(val element_module: Element_phrase_Module?, val modulated_sub_pharse: Modulated_Sub_Phrase?)
        class decide_module_response(val phrase_module: Phrase_Module?, val modulated_pharse: Modulated_Phrase?)

        fun to_words(): Array<Array<Word_Class>> {
            val words = phrase.split(" ")
            val result = ArrayList<Array<Word_Class>>()
            for (word in words) {
                if (word.contains("'")) {
                    result.add(create_word(word.substring(0, word.indexOf("'"))))
                    when (word.substring(word.indexOf("'"))) {
                        "'s" -> result.add(create_word("is"))
                        "'re" -> result.add(create_word("are"))
                    }
                } else {
                    result.add(create_word(word))
                }
            }
            return result.toTypedArray()
        }

        val words = to_words()

        fun parse_element(start_index: Int): pares_element_response {
            var element_result: Element_phrase_Module? = null
            var modulated_result: Modulated_Sub_Phrase? = null
            module_loop@ for (module in element_modules) {
                if (module.optional) continue@module_loop
                var word_index = start_index
                var element_index = 0
                var must_occured = 0
                val modulated_elements = ArrayList<Modulated_Element>()
                phrase_loop@ while (word_index < words.size && element_index < module.elements.size) {
                    val word = words[word_index]
                    val element = module.elements[element_index]
                    if (word.size == 0) break@module_loop
                    if (word.contains(element.type)) {
                        modulated_elements.add(Modulated_Element(element.type, word.get_(element.type)?: Word_Class("")))
                        if (element.word != "" && word[0].word == element.word) {
                            break@phrase_loop
                        }
                        if (element_index == module.elements.lastIndex) {
                            element_result = module
                            element_result.taken = must_occured + 1
                            modulated_result = Modulated_Sub_Phrase(module.sub_phrase_type, modulated_elements.toTypedArray())
                            break@module_loop
                        }
                        word_index++
                        element_index++
                        must_occured++
                    } else if (element.optional) {
                        if (element_index == module.elements.lastIndex && must_occured > 0) {
                            element_result = module
                            element_result.taken = must_occured
                            modulated_result = Modulated_Sub_Phrase(module.sub_phrase_type, modulated_elements.toTypedArray())
                            break@module_loop
                        }
                        element_index++
                    } else {
                        break@phrase_loop
                    }
                }
            }
            return pares_element_response(element_result, modulated_result)
        }

        fun decide_module(): decide_module_response {
            var module_result: Phrase_Module? = null
            var moduleted_result: Modulated_Phrase? = null
            moduule_loop@ for (module in phrase_modules) {
                var word_index = 0
                var element_index = 0
                var must_occur = false
                val modulated_elements = ArrayList<Modulated_Sub_Phrase>()
                phrase_loop@ while (word_index < words.size && element_index < module.elements.size) {
                    val parsed = parse_element(word_index)
                    val word = parsed.element_module
                    val element = module.elements[element_index]
                    if (word == null || parsed.modulated_sub_pharse == null) {
                        break@moduule_loop
                    } else if (word.type.isAssignableFrom(element.type)) {
                        modulated_elements.add(parsed.modulated_sub_pharse)
                        if (word_index == words.lastIndex && (element_index == module.elements.lastIndex || module.elements.optional(element_index))) {
                            module_result = module
                            moduleted_result = Modulated_Phrase(module.type, modulated_elements.toTypedArray())
                            break@moduule_loop
                        }
                        word_index += word.taken
                        element_index++
                        must_occur = true
                    } else if (element.optional) {
                        if (element_index == module.elements.lastIndex && word_index == words.lastIndex && must_occur) {
                            module_result = module
                            break@moduule_loop
                        }
                        element_index++
                    } else {
                        break@phrase_loop
                    }
                }
            }
            return decide_module_response(module_result, moduleted_result)
        }

        val module = decide_module()

        if (module.phrase_module != null && module.modulated_pharse != null) {
            return when (module.phrase_module.type) {
                Phrase_Verbal_CLass::class.java -> return Phrase_Verbal_CLass(module.modulated_pharse)
                else -> Phrase_Class()
            }
        } else {
            return null
        }
    }

}