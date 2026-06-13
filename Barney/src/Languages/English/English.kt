package Languages.English

class LanguageException(val msg : String) : Exception() {
    override val message: String?
        get() = msg
}