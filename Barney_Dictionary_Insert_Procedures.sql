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