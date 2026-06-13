package Languages.English.Adapter

import Languages.English.LanguageException
import Languages.English.Phrases.*
import Languages.English.Words.Word
import Languages.English.Words.Word_Wrapper
import org.json.JSONArray
import org.json.JSONObject

internal abstract class Module {
    abstract fun match(modulation: Modulation): Boolean
}

internal abstract class Base_Module(json_object: JSONObject) : Module() {
    abstract fun match(module: Base_Module): Boolean
    val linkable: Boolean = json_object.getBoolean_("linkable")
}

internal class Word_Module(json_object: JSONObject) : Base_Module(json_object) {
    val word_type: Class<out Word> = Class.forName(json_object.getString("word_type")) as Class<out Word>
    override fun match(modulation: Modulation): Boolean = (modulation is Modulated_Word && word_type.isAssignableFrom(modulation.word_type)) || (modulation is Modulated_SubPhrase && word_type.isAssignableFrom(modulation.word_type))
    override fun match(module: Base_Module): Boolean {
        return (module is Word_Module && word_type.isAssignableFrom(module.word_type)) || (module is SubPhrase_Module && word_type.isAssignableFrom(module.word_type))
    }
    fun match(word: Word_Wrapper): Boolean = word.contains(word_type)
    fun to_modulation(word: Word_Wrapper,link:Modulated_Link?) : Modulation = Modulated_Word(word.get_(word_type),word_type,link)
}

internal abstract class Multi_Module(json_object: JSONObject) : Base_Module(json_object) {
    val elements: Array<Element_Module> = json_object.getModuleArray<Element_Module>("elements") as Array<Element_Module>
    abstract fun to_modulation(elements: Array<Modulation>, link: Modulated_Link?): Modulation
}

internal class Phrase_Module(json_object: JSONObject) : Multi_Module(json_object) {
    val phrase_type: Class<out Phrase> = Class.forName(json_object.getString("phrase_type")) as Class<out Phrase>
    override fun match(modulation: Modulation): Boolean = modulation is Modulated_Phrase && phrase_type.isAssignableFrom(modulation.phrase_type)
    override fun to_modulation(elements: Array<Modulation>, link: Modulated_Link?): Modulation = Modulated_Phrase(phrase_type, elements, link)
    override fun match(module: Base_Module): Boolean {
        return module is Phrase_Module && phrase_type.isAssignableFrom(module.phrase_type)
    }
}

internal class SubPhrase_Module(json_object: JSONObject) : Multi_Module(json_object) {
    val subphrase_type: Class<out SubPhrase> = Class.forName(json_object.getString("subphrase_type")) as Class<out SubPhrase>
    val word_type: Class<out Word> = Class.forName(json_object.getString("word_type")) as Class<out Word>
    override fun match(modulation: Modulation): Boolean = (modulation is Modulated_SubPhrase && modulation.subphrase_type == subphrase_type) || (modulation is Modulated_Word && word_type.isAssignableFrom(modulation.word_type))
    override fun to_modulation(elements: Array<Modulation>, link: Modulated_Link?): Modulation = Modulated_SubPhrase(word_type, subphrase_type, elements, link)
    override fun match(module: Base_Module): Boolean {
        return (module is Word_Module && word_type.isAssignableFrom(module.word_type)) || (module is SubPhrase_Module && word_type.isAssignableFrom(module.word_type))
    }
}

internal abstract class Element_Module(json_object: JSONObject) : Module() {
    abstract val module: Base_Module
    val mandatory: Boolean = json_object.getBoolean_("mandatory")
    val parsable: Boolean = json_object.getBoolean_("parsable")
    abstract val linkable :Boolean
    override fun match(modulation: Modulation): Boolean = module.match(modulation)
}

internal class Element_Word_Module(json_object: JSONObject) : Element_Module(json_object) {
    override val module: Word_Module = Word_Module(json_object)
    val allowed: Array<String>? = json_object.getStringArray("allowed")
    val forbidden: Array<String>? = json_object.getStringArray("forbidden")
    override val linkable: Boolean = module.linkable

    private fun JSONArray.toStringArray(): Array<String> {
        val result = ArrayList<String>()
        (0 until length()).mapTo(result) { getString(it) }
        return result.toTypedArray()
    }

    private fun JSONObject.getStringArray(key: String): Array<String>? {
        return if (has(key)) {
            getJSONArray(key).toStringArray()
        } else {
            null
        }
    }

    override fun match(modulation: Modulation): Boolean = super.match(modulation) && (modulation is Modulated_SubPhrase || modulation is Modulated_Word && modulation.word_type == module.word_type && ((allowed == null && forbidden == null) || (allowed != null && allowed.contains(modulation.word.word) || (forbidden != null && !forbidden.contains(modulation.word.word)))))
}

internal abstract class Element_Multi_Module(json_object: JSONObject) : Element_Module(json_object) {
    abstract val allowed: Array<out Base_Module>?
    abstract val forbidden: Array<out Base_Module>?
    abstract override val module: Multi_Module

    fun Array<out Module>.contains(modulation: Modulation): Boolean = (0..lastIndex).any { get(it).match(modulation) }
    fun to_modulation(elements: Array<Modulation>, link: Modulated_Link?): Modulation = module.to_modulation(elements, link)

    override fun match(modulation: Modulation): Boolean = super.match(modulation) && ((allowed == null && forbidden == null) || (allowed != null && (allowed as Array<out Module>).contains(modulation)) || (forbidden != null && !((forbidden as Array<out Module>).contains(modulation))))
}

internal class Element_SubPhrase_Module(json_object: JSONObject) : Element_Multi_Module(json_object) {
    override val module: SubPhrase_Module = SubPhrase_Module(json_object)
    override val linkable: Boolean = module.linkable
    override val allowed: Array<SubPhrase_Module>? = json_object.getModuleArray("allowed")
    override val forbidden: Array<SubPhrase_Module>? = json_object.getModuleArray("allowed")
}

internal class Element_Phrase_Module(json_object: JSONObject) : Element_Multi_Module(json_object) {
    override val module: Phrase_Module = Phrase_Module(json_object)
    override val linkable: Boolean = module.linkable
    override val allowed: Array<Phrase_Module>? = json_object.getModuleArray("allowed")
    override val forbidden: Array<Phrase_Module>? = json_object.getModuleArray("allowed")
}

internal fun parse_module(json_object: JSONObject): Module {
    return when (json_object.getString("position")) {
        "element" -> when (json_object.getString("module_type")) {
            "word" -> Element_Word_Module(json_object)
            "subphrase" -> Element_SubPhrase_Module(json_object)
            "phrase" -> Element_Phrase_Module(json_object)
            else -> throw LanguageException("Error Parsing JSON Modules")
        }
        "module" -> when (json_object.getString("module_type")) {
            "phrase" -> Phrase_Module(json_object)
            "subphrase" -> SubPhrase_Module(json_object)
            "word" -> Word_Module(json_object)
            else -> throw LanguageException("Error Parsing JSON Modules")
        }
        else -> throw LanguageException("Error Parsing JSON Modules")
    }
}

inline internal fun <reified T : Module> JSONObject.getModuleArray(key: String): Array<T>? {
    return if (has(key)) {
        val array = getJSONArray(key)
        val elements = ArrayList<T>()
        (0 until array.length()).mapTo(elements) { parse_module(array.getJSONObject(it)) as T }
        elements.toTypedArray()
    } else {
        null
    }
}
internal fun JSONObject.getBoolean_(key: String) : Boolean{
    return if (has(key)) {
        getBoolean(key)
    } else {
        false
    }
}

internal fun Array<Element_Module>.has_mandatory(start_index: Int): Boolean = (start_index..lastIndex).any { get(it).mandatory }