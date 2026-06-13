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