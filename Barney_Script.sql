CREATE DATABASE barney;
USE barney;
CREATE TABLE word(
	word CHAR(32) NOT NULL UNIQUE,
    noun BOOLEAN DEFAULT false,
    verb BOOLEAN DEFAULT false,
    adjective BOOLEAN DEFAULT false,
	link BOOLEAN DEFAULT false,
    identifier BOOLEAN DEFAULT false,
	wildcard BOOLEAN DEFAULT false
);
CREATE TABLE noun(
	word CHAR(32) NOT NULL UNIQUE,
    pronoun BOOLEAN DEFAULT false,
    person BOOLEAN DEFAULT false,
    FOREIGN KEY (word) REFERENCES  word(word)
);
CREATE TABLE pronoun(
	word CHAR(32) NOT NULL UNIQUE,
    doer BOOLEAN DEFAULT false,
    done BOOLEAN DEFAULT false,
    possessor_pre BOOLEAN DEFAULT false,
    possessor_pos BOOLEAN DEFAULT false,
    pointer BOOLEAN DEFAULT false,
    FOREIGN KEY (word) REFERENCES  noun(word)
);
CREATE TABLE conjugation_pronoun(
	doer CHAR(32) NOT NULL,
    done CHAR(32) NOT NULL,
    possessor_pre CHAR(32) NOT NULL,
    possessor_pos CHAR(32) NOT NULL,
    FOREIGN KEY (doer) REFERENCES  pronoun(word),
    FOREIGN KEY (done) REFERENCES  pronoun(word),
    FOREIGN KEY (possessor_pre) REFERENCES  pronoun(word),
    FOREIGN KEY (possessor_pos) REFERENCES  pronoun(word)
);
CREATE TABLE person(
	word CHAR(32) NOT NULL UNIQUE,
    male BOOLEAN DEFAULT false,
    female BOOLEAN DEFAULT false,
    FOREIGN KEY (word) REFERENCES  noun(word)
);
CREATE TABLE verb(
	word CHAR(32) NOT NULL UNIQUE,
    infinitive  BOOLEAN DEFAULT false,
    present_simple  BOOLEAN DEFAULT false,
    present_continous  BOOLEAN DEFAULT false,
    past_simple  BOOLEAN DEFAULT false,
    past_participle  BOOLEAN DEFAULT false,
    verb_to_be BOOLEAN DEFAULT false,
    verb_possession BOOLEAN DEFAULT false,
    verb_go BOOLEAN DEFAULT false,
    verb_say BOOLEAN DEFAULT false,
    FOREIGN KEY (word) REFERENCES  word(word)
);
CREATE TABLE conjugation_verb(
	infinitive CHAR(32) NOT NULL,
	pronoun CHAR(32) NOT NULL,
    past_simple CHAR(32) NOT NULL,
    present_simple CHAR(32) NOT NULL,
    present_continous CHAR(32) NOT NULL,
    past_participle CHAR(32) NOT NULL,
    FOREIGN KEY (pronoun) REFERENCES pronoun(word),
    FOREIGN KEY (infinitive) REFERENCES verb(word),
    FOREIGN KEY (past_simple) REFERENCES verb(word),
    FOREIGN KEY (present_simple) REFERENCES verb(word),
    FOREIGN KEY (present_continous) REFERENCES verb(word),
    FOREIGN KEY (past_participle) REFERENCES verb(word)
);
CREATE TABLE adjective(
	word CHAR(32) NOT NULL UNIQUE,
    adjective BOOLEAN DEFAULT false,
    negated BOOLEAN DEFAULT false,
    comparative BOOLEAN DEFAULT false,
    superlative  BOOLEAN DEFAULT false,
    adverb BOOLEAN DEFAULT false,
    FOREIGN KEY (word) REFERENCES  word(word)
);
CREATE TABLE conjugation_adjective(
	adjective CHAR(32) NOT NULL UNIQUE,
    comparative CHAR(32) NULL,
    superlative CHAR(32) NULL,
    adverb CHAR(32) NULL,
    negation CHAR(32) NULL,
    FOREIGN KEY (adjective) REFERENCES adjective(word),
    FOREIGN KEY (comparative) REFERENCES adjective(word),
    FOREIGN KEY (superlative) REFERENCES adjective(word),
    FOREIGN KEY (adverb) REFERENCES adjective(word),
    FOREIGN KEY (negation) REFERENCES adjective(word)
);
CREATE TABLE conjugation_infinitive_adjective(
	infinitive CHAR(32) NOT NULL UNIQUE,
    done CHAR(32) NOT NULL,
    doer CHAR(32) NOT NULL,
    doable CHAR(32) NULL,
    dofull CHAR(32)  NULL,
    doless CHAR(32)  NULL,
    FOREIGN KEY (infinitive) REFERENCES verb(word),
    FOREIGN KEY (done) REFERENCES adjective(word),
	FOREIGN KEY (doer) REFERENCES adjective(word),
	FOREIGN KEY (doable) REFERENCES adjective(word),
	FOREIGN KEY (dofull) REFERENCES adjective(word),
	FOREIGN KEY (doless) REFERENCES adjective(word)
);
CREATE TABLE link(
	word CHAR(32) NOT NULL UNIQUE,
    preposition BOOLEAN DEFAULT false,
    conjenctive BOOLEAN DEFAULT false,
    FOREIGN KEY (word) REFERENCES word(word)
);
DELIMITER $$
CREATE FUNCTION `word_exist` (word_ CHAR(32))
RETURNS BOOLEAN
BEGIN
RETURN !((SELECT word FROM word WHERE word = word_) IS NULL);
END$$
DELIMITER ;
DELIMITER $$
CREATE PROCEDURE `insert_noun` (noun_ CHAR(32))
BEGIN
    IF !(SELECT word_exist(noun_)) THEN
		INSERT INTO word(word) VALUES(noun_);
	END IF;
    IF !(SELECT noun FROM word WHERE word = noun_) THEN
		UPDATE word SET noun = true WHERE word = noun_;
		INSERT INTO noun(word) VALUES(noun_);
	END IF;
END$$
DELIMITER ;
DELIMITER $$
CREATE PROCEDURE `insert_person` (person_ CHAR(32),gender_ CHAR(32))
BEGIN
    CALL insert_noun(person_);
    IF !(SELECT person FROM noun WHERE word = person_) THEN
		UPDATE noun SET person = true WHERE word = person_;
		INSERT INTO person(word) VALUES(person_);
    END IF;
    CASE gender_
		WHEN 'male' THEN UPDATE person SET male = true WHERE word = person_;
		WHEN 'female' THEN UPDATE person SET female = true WHERE word = person_;
	END CASE;
END$$
DELIMITER ;
DELIMITER $$
CREATE PROCEDURE `insert_pronoun` (pronoun_ CHAR(32),conjugation_ CHAR(22))
BEGIN
	CALL insert_noun(pronoun_);
    IF !(SELECT pronoun FROM noun WHERE word = pronoun_) THEN
		UPDATE noun SET pronoun = true WHERE word = pronoun_;
        INSERT INTO pronoun(word) VALUES(pronoun_);
    END IF;
    CASE conjugation_
		WHEN 'doer' THEN Update pronoun SET doer = true WHERE word = pronoun_;
        WHEN 'done' THEN Update pronoun SET done = true WHERE word = pronoun_;
        WHEN 'possessor_pre' THEN Update pronoun SET possessor_pre = true WHERE word = pronoun_;
        WHEN 'possessor_pos' THEN Update pronoun SET possessor_pos = true WHERE word = pronoun_;
        WHEN 'pointer' THEN Update pronoun SET pointer = true WHERE word = pronoun_;
    END CASE;
END$$
DELIMITER ;
DELIMITER $$
CREATE PROCEDURE `insert_conjugation_pronoun` (pronoun_doer_ CHAR(32),pronoun_done_ CHAR(32),pronoun_possessor_pre_ CHAR(32),pronoun_possessor_pos_ CHAR(32))
BEGIN
	CALL insert_pronoun(pronoun_doer_,'doer');
    CALL insert_pronoun(pronoun_done_,'done');
    CALL insert_pronoun(pronoun_possessor_pre_,'possessor_pre');
    CALL insert_pronoun(pronoun_possessor_pos_,'possessor_pos');
    IF (SELECT doer FROM conjugation_pronoun WHERE doer = pronoun_doer_) IS NULL THEN
		INSERT INTO conjugation_pronoun VALUES(pronoun_doer_,pronoun_done_,pronoun_possessor_pre_,pronoun_possessor_pos_);
    END IF;
END$$
DELIMITER ;
DELIMITER $$
CREATE PROCEDURE `insert_verb` (verb_ CHAR(32),tense_ CHAR(17))
BEGIN
    IF !(SELECT word_exist(verb_)) THEN
		INSERT INTO word(word) VALUES(verb_);
	END IF;
    IF !(SELECT verb FROM word WHERE word = verb_) THEN
		UPDATE word SET verb = true WHERE word = verb_;
		INSERT INTO verb(word) VALUES(verb_);
	END IF;
    CASE tense_
		WHEN 'infinitive' THEN UPDATE verb SET infinitive = true WHERE word = verb_;
        WHEN 'present_simple' THEN UPDATE verb SET present_simple = true WHERE word = verb_;
        WHEN 'present_continous' THEN UPDATE verb SET present_continous = true WHERE word = verb_;
        WHEN 'past_simple' THEN UPDATE verb SET past_simple = true WHERE word = verb_;
        WHEN 'past_participle' THEN UPDATE verb SET present_simple = true WHERE word = verb_;
        WHEN 'verb_to_be' THEN UPDATE verb SET verb_to_be = true WHERE word = verb_;
        WHEN 'verb_possession' THEN UPDATE verb SET verb_possession = true WHERE word = verb_;
        WHEN 'verb_go' THEN UPDATE verb SET verb_go = true WHERE word = verb_;
        WHEN 'verb_say' THEN UPDATE verb SET verb_say = true WHERE word = verb_;
    END CASE;
END$$
DELIMITER ;
DELIMITER $$
CREATE PROCEDURE `insert_conjugation_verb` (infinitive_ CHAR(32),pronoun_doer_ CHAR(32), past_ CHAR(32) ,present_simple_ CHAR(32) , present_continous_ CHAR(32) , past_participle_ CHAR(32))
BEGIN
	CALL insert_verb(infinitive_,'infinitive');
    CALL insert_verb(present_simple_,'present_simple');
    CALL insert_verb(present_continous_,'present_continous');
    CALL insert_verb(past_,'past_simple');
    CALL insert_verb(past_participle_,'past_participle');
    IF (SELECT infinitive FROM conjugation_verb WHERE pronoun = pronoun_doer_ AND infinitive = infinitive_) IS NULL THEN
		INSERT INTO conjugation_verb VALUES(infinitive_,pronoun_doer_,past_,present_simple_,present_continous_,past_participle_);
    END IF;
END$$
DELIMITER ;
DELIMITER $$
CREATE PROCEDURE `insert_adjective` (adjective_ CHAR(32),type_ CHAR(32),negated_ BOOLEAN)
BEGIN
	IF !(SELECT word_exist(adjective_)) THEN
		INSERT INTO word(word) VALUES(adjective_);
    END IF;
    IF !(SELECT adjective FROM word WHERE word = adjective_) THEN
		UPDATE word SET adjective = true WHERE word = adjective_;
        INSERT INTO adjective(word,negated) VALUES(adjective_,negated_);
    END IF;
    CASE type_
		WHEN 'adjective' THEN UPDATE adjective SET adjective = true WHERE word = adjective_;
        WHEN 'comparative' THEN UPDATE adjective SET comparative = true WHERE word = adjective_;
        WHEN 'superlative' THEN UPDATE adjective SET superlative = true WHERE word = adjective_;
        WHEN 'adverb' THEN UPDATE adjective SET adverb = true WHERE word = adjective_;
    END CASE;
END$$
DELIMITER ;
DELIMITER $$
CREATE PROCEDURE `insert_conjugation_adjective` (adjective_ CHAR(32),comparative_ CHAR(32),superlative_ CHAR(32),adverb_ CHAR(32),negation_ CHAR(32))
BEGIN
	CALL insert_adjective(adjective_,'adjective',false);
    CALL insert_adjective(comparative_,'comparative',false);
    IF !(SELECT superlative_ is NULL) THEN CALL insert_adjective(superlative_,'superlative',false); END IF;
    CALL insert_adjective(adverb_,'adverb',false);
    IF !(SELECT negation_ is NULL) THEN CALL insert_adjective(negation_,'adjective',true); END IF;
    IF (SELECT adjective FROM conjugation_adjective WHERE adjective = adjective_) IS NULL THEN
		INSERT INTO conjugation_adjective VALUES(adjective_,comparative_,superlative_,adverb_,negation_);
    END IF;
END$$
DELIMITER ;
DELIMITER $$
CREATE PROCEDURE `insert_conjugation_infinitive_adjective` (infinitive_ CHAR(32),done_ CHAR(32),doer_ CHAR(32),doable_ CHAR(32),dofull CHAR(32),doless CHAR(32),negated_ BOOLEAN)
BEGIN
	CALL insert_verb(infinitive_,"infinitive");
    CALL insert_adjective(done_,'adjective',negated_);
    CALL insert_adjective(doer_,'adjective',negated_);
    CALL insert_adjective(doable_,'adjective',negated_);
    IF !(SELECT dofull IS NULL) THEN CALL insert_adjective(dofull,'adjective',negated_); END IF;
    IF !(SELECT doless IS NULL) THEN CALL insert_adjective(doless,'adjective',negated_); END IF;
    IF (SELECT infinitive FROM conjugation_infinitive_adjective WHERE infinitive = infinitive_) IS NULL THEN
		INSERT INTO conjugation_infinitive_adjective VALUES(infinitive_,done_,doer_,doable_,dofull,doless);
    END IF;
END$$
DELIMITER ;
DELIMITER $$
CREATE PROCEDURE `insert_link` (link_ CHAR(32),type_ CHAR(17))
BEGIN
    IF !(SELECT word_exist(link_)) THEN
		INSERT INTO word(word) VALUES(link_);
	END IF;
    IF !(SELECT link FROM word WHERE word = link_) THEN
		UPDATE word SET link = true WHERE word = link_;
        INSERT INTO link(word) VALUES(link_);
    END IF;
    CASE type_
		WHEN 'conjenctive' THEN UPDATE link SET conjenctive = true WHERE word = link_;
		WHEN 'preposition' THEN UPDATE link SET preposition = true WHERE word = link_;
    END CASE;
END$$
DELIMITER ;
DELIMITER $$
CREATE PROCEDURE `insert_wildcard` (wildcard_  char(32))
BEGIN
	IF !(SELECT word_exist(wildcard_)) THEN
		INSERT INTO word(word,wildcard) VALUES(wildcard_,true);
    END IF;
END$$
DELIMITER ;
INSERT INTO word(word,identifier) values('a',true);
INSERT INTO word(word,identifier) values('an',true);
INSERT INTO word(word,identifier) values('the',true);
call insert_pronoun('this','pointer');
call insert_pronoun('these','pointer');
call insert_pronoun('those','pointer');
call insert_conjugation_pronoun('he','him','his','his');
call insert_conjugation_pronoun('she','her','her','hers');
call insert_conjugation_pronoun('it','it','its','its');
call insert_conjugation_pronoun('i','me','my','mine');
call insert_conjugation_pronoun('you','you','your','yours');
call insert_conjugation_pronoun('we','us','our','ours');
call insert_conjugation_pronoun('they','them','their','theirs');
call insert_conjugation_verb('play','he','played','plays','playing','played');
call insert_conjugation_verb('play','she','played','plays','playing','played');
call insert_conjugation_verb('play','it','played','plays','playing','played');
call insert_conjugation_verb('play','i','played','play','playing','played');
call insert_conjugation_verb('play','you','played','play','playing','played');
call insert_conjugation_verb('play','we','played','play','playing','played');
call insert_conjugation_verb('play','they','played','play','playing','played');
call insert_conjugation_verb('love','he','loved','loves','loving','loved');
call insert_conjugation_verb('love','she','loved','loves','loving','loved');
call insert_conjugation_verb('love','it','loved','loves','loving','loved');
call insert_conjugation_verb('love','i','loved','love','loving','loved');
call insert_conjugation_verb('love','you','loved','love','loving','loved');
call insert_conjugation_verb('love','we','loved','love','loving','loved');
call insert_conjugation_verb('love','they','loved','love','loving','loved');
call insert_conjugation_verb('kill','he','killed','kills','killing','killed');
call insert_conjugation_verb('kill','she','killed','kills','killing','killed');
call insert_conjugation_verb('kill','it','killed','kills','killing','killed');
call insert_conjugation_verb('kill','i','killed','kill','killing','killed');
call insert_conjugation_verb('kill','you','killed','kill','killing','killed');
call insert_conjugation_verb('kill','we','killed','kill','killing','killed');
call insert_conjugation_verb('kill','they','killed','kill','killing','killed');
call insert_conjugation_verb('be','he','was','is','being','been');
call insert_verb('be','verb_to_be');
call insert_verb('was','verb_to_be');
call insert_verb('is','verb_to_be');
call insert_verb('being','verb_to_be');
call insert_verb('been','verb_to_be');
call insert_conjugation_verb('be','she','was','is','being','been');
call insert_conjugation_verb('be','it','was','is','being','been');
call insert_conjugation_verb('be','i','were','are','being','been');
call insert_verb('were','verb_to_be');
call insert_verb('are','verb_to_be');
call insert_conjugation_verb('be','you','were','are','being','been');
call insert_conjugation_verb('be','we','were','are','being','been');
call insert_conjugation_verb('be','they','were','are','being','been');
call insert_conjugation_verb('have','he','had','has','having','had');
call insert_verb('have','verb_possession');
call insert_verb('had','verb_possession');
call insert_verb('has','verb_possession');
call insert_verb('having','verb_possession');
call insert_conjugation_verb('have','she','had','has','having','had');
call insert_conjugation_verb('have','it','had','has','having','had');
call insert_conjugation_verb('have','i','had','have','having','had');
call insert_conjugation_verb('have','you','had','have','having','had');
call insert_conjugation_verb('have','we','had','have','having','had');
call insert_conjugation_verb('have','they','had','have','having','had');
call insert_conjugation_verb('go','he','went','goes','going','gone');
call insert_verb('go','verb_go');
call insert_verb('went','verb_go');
call insert_verb('goes','verb_go');
call insert_verb('going','verb_go');
call insert_verb('gone','verb_go');
call insert_conjugation_verb('go','she','went','goes','going','gone');
call insert_conjugation_verb('go','it','went','goes','going','gone');
call insert_conjugation_verb('go','i','went','go','going','gone');
call insert_conjugation_verb('go','you','went','go','going','gone');
call insert_conjugation_verb('go','we','went','go','going','gone');
call insert_conjugation_verb('go','they','went','go','going','gone');
CALL insert_conjugation_adjective('fast','faster','fastest','fastly',null);
CALL insert_conjugation_adjective('slow','slower','slowest','slowly',null);
CALL insert_conjugation_adjective('crazy','crazier','craziest','crazily','uncrazy');
CALL insert_person('sam','male');
CALL insert_noun('car');
CALL insert_noun('rock');
CALL insert_noun('wall');
CALL insert_noun('mountain');
CALL insert_person('jack','male');
CALL insert_person('micheal','male');
CALL insert_person('emma','female');
CALL insert_person('sandy','female');
CALL insert_person('penny','female');
CALL insert_link('and','conjenctive');
CALL insert_link('or','conjenctive');
CALL insert_link('that','conjenctive');
CALL insert_link('when','conjenctive');
CALL insert_link('which','conjenctive');
CALL insert_link('on','preposition');
CALL insert_link('in','preposition');
CALL insert_link('of','preposition');
CALL insert_link('from','preposition');
CALL insert_link('at','preposition');
CALL insert_link('to','preposition');
call insert_conjugation_verb('say','he','said','says','saying','said');
call insert_verb('say','verb_say');
call insert_verb('said','verb_say');
call insert_verb('says','verb_say');
call insert_verb('saying','verb_say');
call insert_conjugation_verb('say','she','said','says','saying','said');
call insert_conjugation_verb('say','it','said','says','saying','said');
call insert_conjugation_verb('say','i','said','say','saying','said');
call insert_conjugation_verb('say','you','said','say','saying','said');
call insert_conjugation_verb('say','we','said','say','saying','said');
call insert_conjugation_verb('say','they','said','say','saying','said');
call insert_conjugation_verb('talk','he','talked','talks','talking','talked');
call insert_conjugation_verb('talk','she','talked','talks','talking','talked');
call insert_conjugation_verb('talk','it','talked','talks','talking','talked');
call insert_conjugation_verb('talk','i','talked','talk','talking','talked');
call insert_conjugation_verb('talk','you','talked','talk','talking','talked');
call insert_conjugation_verb('talk','we','talked','talk','talking','talked');
call insert_conjugation_verb('talk','they','talked','talk','talking','talked');
CALL insert_link('about','preposition');
CALL insert_conjugation_adjective('good','better','best','well','nogood');
CALL insert_conjugation_adjective('strong','stronger','strongest','strongly',null);
call insert_conjugation_verb('hate','he','hated','hates','hating','hated');
call insert_conjugation_verb('hate','she','hated','hates','hating','hated');
call insert_conjugation_verb('hate','it','hated','hates','hating','hated');
call insert_conjugation_verb('hate','i','hated','hate','hating','hated');
call insert_conjugation_verb('hate','you','hated','hate','hating','hated');
call insert_conjugation_verb('hate','we','hated','hate','hating','hated');
call insert_conjugation_verb('hate','they','hated','hate','hating','hated');
CALL insert_noun('corruption');
CALL insert_wildcard('if');
call insert_wildcard('then');