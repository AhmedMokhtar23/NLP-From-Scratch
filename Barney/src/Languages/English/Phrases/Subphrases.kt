package Languages.English.Phrases

abstract class SubPhrase() : English_Element()

abstract class Noun() : SubPhrase()
class Noun_one() : Noun()

abstract class Verb() : SubPhrase()
class Verb_one() : Verb()
class Verb_near_future() : Verb()

abstract class Adjective() : SubPhrase()
class Adjective_compare() : Adjective()