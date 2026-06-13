import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.*;
import java.util.ArrayList;

public class Main_Screen extends Stage {
    ObservableList<String> Queries;
    ListView lstv_Queries;
    File Script_file;
    private TextField txt_pronoun_doer, txt_pronoun_done, txt_pronoun_possessor_pre, txt_pronoun_possessor_pos, txt_verb_infinitive, txt_verb_he_present_simple,
            txt_verb_he_present_continous, txt_verb_he_past, txt_verb_he_past_participle, txt_verb_she_present_simple, txt_verb_she_present_continous,
            txt_verb_she_past, txt_verb_she_past_participle, txt_verb_it_present_simple, txt_verb_it_present_continous, txt_verb_it_past,
            txt_verb_it_past_participle, txt_verb_i_present_simple, txt_verb_i_present_continous, txt_verb_i_past, txt_verb_i_past_participle,
            txt_verb_you_present_simple, txt_verb_you_present_continous, txt_verb_you_past, txt_verb_you_past_participle, txt_verb_we_present_simple,
            txt_verb_we_present_continous, txt_verb_we_past, txt_verb_we_past_participle, txt_verb_they_present_simple, txt_verb_they_present_continous,
            txt_verb_they_past, txt_verb_they_past_participle, txt_adjective_adjective, txt_adjective_negation, txt_adjective_comperative, txt_adjective_superlative,
            txt_adjective_adverb, txt_script_file, txt_infinitive_infinitive, txt_infinitive_done, txt_infinitive_doer, txt_infinitive_doable,
            txt_infinitive_dofull, txt_infinitive_doless, txt_other_noun, txt_other_person, txt_other_conjenctive;
    ChoiceBox chs_verb_type, chs_other_person_t, chs_other_conjenctive_t;
    Button btn_delete, btn_clear, btn_save, btn_execute, btn_open, btn_create, btn_close;
    Label lbl_script, lbl_script_path;
    Node insert_pane, edit_pane;
    Scene scene;

    public Main_Screen() throws Exception {
        scene = new Scene(FXMLLoader.load(getClass().getResource("Main_Screen.fxml")));
        setScene(scene);
        setTitle("Barney Database Scripter");
        setResizable(false);
        load_controlls();
    }

    void load_controlls() {

        lbl_script = (Label) scene.lookup("#lbl_script");
        lbl_script_path = (Label) scene.lookup("#lbl_script_path");

        insert_pane = scene.lookup("#insert_pane");
        edit_pane = scene.lookup("#edit_pane");

        Queries = FXCollections.observableArrayList();
        lstv_Queries = ((ListView) scene.lookup("#lst_statments"));
        lstv_Queries.setItems(Queries);
        lstv_Queries.focusedProperty().addListener(event -> {
            if (lstv_Queries.getSelectionModel().getSelectedItem() != null)
                scene.lookup("#btn_delete").setDisable(false);
        });

        btn_open = (Button) scene.lookup("#btn_open");
        btn_open.setOnAction(event -> btn_open());
        btn_delete = (Button) scene.lookup("#btn_delete");
        btn_delete.setOnAction(event -> btn_delete());
        btn_clear = (Button) scene.lookup("#btn_clear");
        btn_clear.setOnAction(event -> btn_clear());
        btn_create = (Button) scene.lookup("#btn_create");
        btn_create.setOnAction(event -> btn_create());
        btn_save = (Button) scene.lookup("#btn_save");
        btn_save.setOnAction(event -> btn_save());
        btn_execute = (Button) scene.lookup("#btn_execute");
        btn_execute.setOnAction(event -> btn_execute());
        btn_close = (Button) scene.lookup("#btn_close");
        btn_close.setOnAction(event -> btn_close());

        txt_script_file = ((TextField) scene.lookup("#txt_script_location"));

        /*
        ========================================
        Pronoun Controls :-
        ========================================
         */

        ((Button) scene.lookup("#btn_pronoun_clear")).setOnAction(event -> btn_pronoun_clear());
        ((Button) scene.lookup("#btn_pronoun_insert")).setOnAction(event -> btn_pronoun_insert());
        ((Button) scene.lookup("#btn_pronoun_delete")).setOnAction(event -> btn_verb_delete());

        txt_pronoun_doer = (TextField) scene.lookup("#txt_pronoun_doer");
        txt_pronoun_doer.focusedProperty().addListener(event -> text_validate(txt_pronoun_doer));

        txt_pronoun_done = (TextField) scene.lookup("#txt_pronoun_done");
        txt_pronoun_done.focusedProperty().addListener(event -> text_validate(txt_pronoun_done));

        txt_pronoun_possessor_pre = (TextField) scene.lookup("#txt_pronoun_possessor_pre");
        txt_pronoun_possessor_pre.focusedProperty().addListener(event -> text_validate(txt_pronoun_possessor_pre));

        txt_pronoun_possessor_pos = (TextField) scene.lookup("#txt_pronoun_possessor_pos");
        txt_pronoun_possessor_pos.focusedProperty().addListener(event -> text_validate(txt_pronoun_possessor_pos));

        /*
        ========================================
        Verb Controls :-
        =======================================
         */

        ((Button) scene.lookup("#btn_verb_clear")).setOnAction(event -> btn_verb_clear());
        ((Button) scene.lookup("#btn_verb_delete")).setOnAction(event -> btn_verb_delete());
        ((Button) scene.lookup("#btn_verb_insert")).setOnAction(event -> btn_verb_insert());

        chs_verb_type = (ChoiceBox) scene.lookup("#chs_verb_type");
        chs_verb_type.setItems(FXCollections.observableArrayList("verb","verb_to_be","verb_possession","verb_go","verb_say"));
        chs_verb_type.getSelectionModel().select(0);

        txt_verb_infinitive = (TextField) scene.lookup("#txt_verb_infinitive");
        txt_verb_infinitive.focusedProperty().addListener(event -> {
            text_validate(txt_verb_infinitive);
            if (txt_verb_infinitive.getText().length() > 1) {
                conjugate_verb();
            }
        });
        txt_verb_infinitive.setOnKeyPressed(event -> enter_pressed_infinitive(event.getCode()));

        txt_verb_he_present_simple = (TextField) scene.lookup("#txt_verb_he_present_simple");
        txt_verb_he_present_simple.focusedProperty().addListener(event -> text_validate(txt_verb_he_present_simple));
        txt_verb_he_present_simple.setOnKeyPressed(event -> enter_pressed_present_simple(txt_verb_he_present_simple, event.getCode()));

        txt_verb_he_present_continous = (TextField) scene.lookup("#txt_verb_he_present_continous");
        txt_verb_he_present_continous.focusedProperty().addListener(event -> text_validate(txt_verb_he_present_simple));
        txt_verb_he_present_continous.setOnKeyPressed(event -> enter_pressed_present_continous(txt_verb_he_present_continous, event.getCode()));

        txt_verb_he_past = (TextField) scene.lookup("#txt_verb_he_past");
        txt_verb_he_past.focusedProperty().addListener(event -> text_validate(txt_verb_he_past));
        txt_verb_he_past.setOnKeyPressed(event -> enter_pressed_past(txt_verb_he_past, event.getCode()));

        txt_verb_he_past_participle = (TextField) scene.lookup("#txt_verb_he_past_participle");
        txt_verb_he_past_participle.focusedProperty().addListener(event -> text_validate(txt_verb_he_past_participle));
        txt_verb_he_past_participle.setOnKeyPressed(event -> enter_pressed_past_participle(txt_verb_he_past_participle, event.getCode()));

        txt_verb_she_present_simple = (TextField) scene.lookup("#txt_verb_she_present_simple");
        txt_verb_she_present_simple.focusedProperty().addListener(event -> text_validate(txt_verb_she_present_simple));
        txt_verb_she_present_simple.setOnKeyPressed(event -> enter_pressed_present_simple(txt_verb_she_present_simple, event.getCode()));

        txt_verb_she_present_continous = (TextField) scene.lookup("#txt_verb_she_present_continous");
        txt_verb_she_present_continous.focusedProperty().addListener(event -> text_validate(txt_verb_she_present_continous));
        txt_verb_she_present_continous.setOnKeyPressed(event -> enter_pressed_present_continous(txt_verb_she_present_continous, event.getCode()));

        txt_verb_she_past = (TextField) scene.lookup("#txt_verb_she_past");
        txt_verb_she_past.focusedProperty().addListener(event -> text_validate(txt_verb_she_past));
        txt_verb_she_past.setOnKeyPressed(event -> enter_pressed_past(txt_verb_she_past, event.getCode()));

        txt_verb_she_past_participle = (TextField) scene.lookup("#txt_verb_she_past_participle");
        txt_verb_she_past_participle.focusedProperty().addListener(event -> text_validate(txt_verb_she_past_participle));
        txt_verb_she_past_participle.setOnKeyPressed(event -> enter_pressed_past_participle(txt_verb_she_past_participle, event.getCode()));

        txt_verb_it_present_simple = (TextField) scene.lookup("#txt_verb_it_present_simple");
        txt_verb_it_present_simple.focusedProperty().addListener(event -> text_validate(txt_verb_it_present_simple));
        txt_verb_it_present_simple.setOnKeyPressed(event -> enter_pressed_present_simple(txt_verb_it_present_simple, event.getCode()));

        txt_verb_it_present_continous = (TextField) scene.lookup("#txt_verb_it_present_continous");
        txt_verb_it_present_continous.focusedProperty().addListener(event -> text_validate(txt_verb_it_present_continous));
        txt_verb_it_present_continous.setOnKeyPressed(event -> enter_pressed_present_continous(txt_verb_it_present_continous, event.getCode()));

        txt_verb_it_past = (TextField) scene.lookup("#txt_verb_it_past");
        txt_verb_it_past.focusedProperty().addListener(event -> text_validate(txt_verb_it_past));
        txt_verb_it_past.setOnKeyPressed(event -> enter_pressed_past(txt_verb_it_past, event.getCode()));

        txt_verb_it_past_participle = (TextField) scene.lookup("#txt_verb_it_past_participle");
        txt_verb_it_past_participle.focusedProperty().addListener(event -> text_validate(txt_verb_it_past_participle));
        txt_verb_it_past_participle.setOnKeyPressed(event -> enter_pressed_past_participle(txt_verb_it_past_participle, event.getCode()));

        txt_verb_i_present_simple = (TextField) scene.lookup("#txt_verb_i_present_simple");
        txt_verb_i_present_simple.focusedProperty().addListener(event -> text_validate(txt_verb_i_present_simple));
        txt_verb_i_present_simple.setOnKeyPressed(event -> enter_pressed_present_simple(txt_verb_i_present_simple, event.getCode()));

        txt_verb_i_present_continous = (TextField) scene.lookup("#txt_verb_i_present_continous");
        txt_verb_i_present_continous.focusedProperty().addListener(event -> text_validate(txt_verb_i_present_continous));
        txt_verb_i_present_continous.setOnKeyPressed(event -> enter_pressed_present_continous(txt_verb_i_present_continous, event.getCode()));

        txt_verb_i_past = (TextField) scene.lookup("#txt_verb_i_past");
        txt_verb_i_past.focusedProperty().addListener(event -> text_validate(txt_verb_i_past));
        txt_verb_i_past.setOnKeyPressed(event -> enter_pressed_past(txt_verb_i_past, event.getCode()));

        txt_verb_i_past_participle = (TextField) scene.lookup("#txt_verb_i_past_participle");
        txt_verb_i_past_participle.focusedProperty().addListener(event -> text_validate(txt_verb_i_past_participle));
        txt_verb_i_past_participle.setOnKeyPressed(event -> enter_pressed_past_participle(txt_verb_i_past_participle, event.getCode()));

        txt_verb_you_present_simple = (TextField) scene.lookup("#txt_verb_you_present_simple");
        txt_verb_you_present_simple.focusedProperty().addListener(event -> text_validate(txt_verb_you_present_simple));
        txt_verb_you_present_simple.setOnKeyPressed(event -> enter_pressed_present_simple(txt_verb_you_present_simple, event.getCode()));

        txt_verb_you_present_continous = (TextField) scene.lookup("#txt_verb_you_present_continous");
        txt_verb_you_present_continous.focusedProperty().addListener(event -> text_validate(txt_verb_you_present_continous));
        txt_verb_you_present_continous.setOnKeyPressed(event -> enter_pressed_present_continous(txt_verb_you_present_continous, event.getCode()));

        txt_verb_you_past = (TextField) scene.lookup("#txt_verb_you_past");
        txt_verb_you_past.focusedProperty().addListener(event -> text_validate(txt_verb_you_past));
        txt_verb_you_past.setOnKeyPressed(event -> enter_pressed_past(txt_verb_you_past, event.getCode()));

        txt_verb_you_past_participle = (TextField) scene.lookup("#txt_verb_you_past_participle");
        txt_verb_you_past_participle.focusedProperty().addListener(event -> text_validate(txt_verb_you_past_participle));
        txt_verb_you_past_participle.setOnKeyPressed(event -> enter_pressed_past_participle(txt_verb_you_past_participle, event.getCode()));

        txt_verb_we_present_simple = (TextField) scene.lookup("#txt_verb_we_present_simple");
        txt_verb_we_present_simple.focusedProperty().addListener(event -> text_validate(txt_verb_we_present_simple));
        txt_verb_we_present_simple.setOnKeyPressed(event -> enter_pressed_present_simple(txt_verb_we_present_simple, event.getCode()));

        txt_verb_we_present_continous = (TextField) scene.lookup("#txt_verb_we_present_continous");
        txt_verb_we_present_continous.focusedProperty().addListener(event -> text_validate(txt_verb_we_present_continous));
        txt_verb_we_present_continous.setOnKeyPressed(event -> enter_pressed_present_continous(txt_verb_we_present_continous, event.getCode()));

        txt_verb_we_past = (TextField) scene.lookup("#txt_verb_we_past");
        txt_verb_we_past.focusedProperty().addListener(event -> text_validate(txt_verb_we_past));
        txt_verb_we_past.setOnKeyPressed(event -> enter_pressed_past(txt_verb_we_past, event.getCode()));

        txt_verb_we_past_participle = (TextField) scene.lookup("#txt_verb_we_past_participle");
        txt_verb_we_past_participle.focusedProperty().addListener(event -> text_validate(txt_verb_we_past_participle));
        txt_verb_we_past_participle.setOnKeyPressed(event -> enter_pressed_past_participle(txt_verb_we_past_participle, event.getCode()));

        txt_verb_they_present_simple = (TextField) scene.lookup("#txt_verb_they_present_simple");
        txt_verb_they_present_simple.focusedProperty().addListener(event -> text_validate(txt_verb_they_present_simple));
        txt_verb_they_present_simple.setOnKeyPressed(event -> enter_pressed_present_simple(txt_verb_they_present_simple, event.getCode()));

        txt_verb_they_present_continous = (TextField) scene.lookup("#txt_verb_they_present_continous");
        txt_verb_they_present_continous.focusedProperty().addListener(event -> text_validate(txt_verb_they_present_continous));

        txt_verb_they_past = (TextField) scene.lookup("#txt_verb_they_past");
        txt_verb_they_past.focusedProperty().addListener(event -> text_validate(txt_verb_they_past));
        txt_verb_they_past.setOnKeyPressed(event -> enter_pressed_past(txt_verb_they_past, event.getCode()));

        txt_verb_they_past_participle = (TextField) scene.lookup("#txt_verb_they_past_participle");
        txt_verb_they_past_participle.focusedProperty().addListener(event -> text_validate(txt_verb_they_past_participle));
        txt_verb_they_past_participle.setOnKeyPressed(event -> enter_pressed_past_participle(txt_verb_they_past_participle, event.getCode()));

        /*
        ==============================================
        Adjective Controls :-
        ==============================================
         */

        ((Button) scene.lookup("#btn_adjective_clear")).setOnAction(event -> btn_adjective_clear());
        ((Button) scene.lookup("#btn_adjective_delete")).setOnAction(event -> btn_adjective_delete());
        ((Button) scene.lookup("#btn_adjective_insert")).setOnAction(event -> btn_adjective_insert());

        txt_adjective_adjective = (TextField) scene.lookup("#txt_adjective_adjective");
        txt_adjective_adjective.focusedProperty().addListener(event -> adjective_focus_changed());
        txt_adjective_adjective.setOnKeyPressed(event -> adjective_enter_pressed(event.getCode()));

        txt_adjective_comperative = (TextField) scene.lookup("#txt_adjective_comperative");
        txt_adjective_comperative.focusedProperty().addListener(event -> text_validate(txt_adjective_comperative));

        txt_adjective_superlative = (TextField) scene.lookup("#txt_adjective_superlative");
        txt_adjective_superlative.focusedProperty().addListener(event -> text_validate(txt_adjective_superlative));

        txt_adjective_adverb = (TextField) scene.lookup("#txt_adjective_adverb");
        txt_adjective_adverb.focusedProperty().addListener(event -> text_validate(txt_adjective_adverb));

        txt_adjective_negation = (TextField) scene.lookup("#txt_adjective_negation");
        txt_adjective_negation.focusedProperty().addListener(event -> text_validate(txt_adjective_negation));


        /*
        ===============================================
        Infinitive Insert Controls :-
        ===============================================
         */

        ((Button) scene.lookup("#btn_infinitive_clear")).setOnAction(event -> btn_infinitive_clear());
        ((Button) scene.lookup("#btn_infinitive_delete")).setOnAction(event -> btn_infinitive_delete());
        ((Button) scene.lookup("#btn_infinitive_insert")).setOnAction(event -> btn_infinitive_insert());

        txt_infinitive_infinitive = (TextField) scene.lookup("#txt_infinitive_infinitive");
        txt_infinitive_infinitive.focusedProperty().addListener(event -> focus_changed_infinitive());

        txt_infinitive_doer = (TextField) scene.lookup("#txt_infinitive_doer");
        txt_infinitive_doer.focusedProperty().addListener(event -> text_validate(txt_infinitive_doer));

        txt_infinitive_done = (TextField) scene.lookup("#txt_infinitive_done");
        txt_infinitive_done.focusedProperty().addListener(event -> text_validate(txt_infinitive_done));

        txt_infinitive_doable = (TextField) scene.lookup("#txt_infinitive_doable");
        txt_infinitive_doable.focusedProperty().addListener(event -> text_validate(txt_infinitive_doable));

        txt_infinitive_dofull = (TextField) scene.lookup("#txt_infinitive_dofull");
        txt_infinitive_dofull.focusedProperty().addListener(event -> text_validate(txt_infinitive_dofull));

        txt_infinitive_doless = (TextField) scene.lookup("#txt_infinitive_doless");
        txt_infinitive_doless.focusedProperty().addListener(event -> text_validate(txt_infinitive_doless));

        /*
        ==================================================
        Other Insert Controls :-
        ==================================================
         */

        ((Button) scene.lookup("#btn_other_clear")).setOnAction(event -> btn_other_clear());
        ((Button) scene.lookup("#btn_other_delete")).setOnAction(event -> btn_other_delete());
        ((Button) scene.lookup("#btn_other_insert")).setOnAction(event -> btn_other_insert());

        txt_other_noun = (TextField) scene.lookup("#txt_other_noun");
        txt_other_noun.focusedProperty().addListener(event -> text_validate(txt_other_noun));
        txt_other_noun.setOnKeyPressed(event -> other_enter_pressed(event.getCode(), txt_other_noun));

        txt_other_person = (TextField) scene.lookup("#txt_other_person");
        txt_other_person.focusedProperty().addListener(event -> text_validate(txt_other_person));
        txt_other_person.setOnKeyPressed(event -> other_enter_pressed(event.getCode(), txt_other_person));

        txt_other_conjenctive = (TextField) scene.lookup("#txt_other_conjenctive");
        txt_other_conjenctive.focusedProperty().addListener(event -> text_validate(txt_other_conjenctive));
        txt_other_conjenctive.setOnKeyPressed(event -> other_enter_pressed(event.getCode(), txt_other_conjenctive));

        chs_other_person_t = (ChoiceBox) scene.lookup("#chs_other_person_t");
        chs_other_person_t.setItems(FXCollections.observableArrayList("male", "female"));
        chs_other_person_t.getSelectionModel().select(0);

        chs_other_conjenctive_t = (ChoiceBox) scene.lookup("#chs_other_conjenctive_t");
        chs_other_conjenctive_t.setItems(FXCollections.observableArrayList("conjenctive", "preposition"));
        chs_other_conjenctive_t.getSelectionModel().select(0);
    }

    /*
    ================================
    General Algorithms :-
    ==================================
     */

    boolean text_validate(TextField txt) {
        boolean valid = true;
        String word = txt.getText();
        word = word.trim();
        if (word.length() > 2) {
            for (char c : word.toCharArray()) {
                if (!Character.isLetter(c)) valid = false;
            }
            if (valid) {
                word = word.toLowerCase();
            }
        }
        if (!valid) {
            word = clean(word);
        }
        txt.setText(word);
        return valid;
    }

    String clean(String s) {
        String result = "";
        for (int i = 0; i < s.length(); i++) {
            char c = s.toCharArray()[i];
            if (Character.isLetter(c)) result += c;
        }
        return result;
    }

    void add_query(String[] query) {
        for (int i = 0; i < query.length; i++) {
            add_query(query[i]);
        }
    }

    void add_query(String query) {
        boolean exist = false;
        for (int i = 0; i < Queries.size(); i++) {
            if (Queries.get(i).equals(query)) exist = true;
        }
        if (!exist) {
            Queries.add(query);
            handle_btns();
            btn_save.setDisable(false);
        }
    }

    /*
    ================================
    File Pane :-
    ==================================
     */

    void open(File f) {
        if (f != null) {
            txt_script_file.setText(f.getAbsolutePath());
            try {
                BufferedReader reader = new BufferedReader(new FileReader(f));
                Queries.clear();
                String line;
                while ((line = reader.readLine()) != null) {
                    Queries.add(line);
                }
                reader.close();
                insert_pane.setDisable(false);
                edit_pane.setDisable(false);
                btn_close.setDisable(false);
                handle_btns();
                btn_save.setDisable(true);
                Script_file = f;
                lbl_script.setText(f.getName());
                lbl_script_path.setText(f.getAbsolutePath());
            } catch (Exception e) {
                storage_error();
            }
        }
    }

    void btn_open() {
        FileChooser a = new FileChooser();
        File f = a.showOpenDialog(this);
        open(f);
    }

    void btn_create() {
        FileChooser a = new FileChooser();
        File f = a.showSaveDialog(this);
        if (f != null) {
            try {
                if (f.createNewFile()) open(f);
                else storage_error();

            } catch (Exception e) {
                storage_error();
            }
        }
    }

    void btn_close() {
        Queries.clear();
        handle_btns();
        Script_file = null;
        insert_pane.setDisable(true);
        edit_pane.setDisable(true);
        txt_script_file.setText("");
        btn_open.setDisable(false);
        btn_create.setDisable(false);
        btn_close.setDisable(true);
        lbl_script.setText("No Script Is Loaded");
        lbl_script_path.setText("");
    }

    void storage_error() {
        try {
            Message_Box b = new Message_Box("File Access Error");
            b.show();
        } catch (Exception ee) {
        }
    }
    /*
    ====================================
    Prononn Insert Tab :-
    ==================================
     */

    void btn_pronoun_clear() {
        txt_pronoun_doer.setText("");
        txt_pronoun_done.setText("");
        txt_pronoun_possessor_pos.setText("");
        txt_pronoun_possessor_pre.setText("");
    }

    void btn_pronoun_insert() {
        if (check_pronoun_feilds()) {
            add_query(create_pronoun_query());
            btn_pronoun_clear();
        }
    }

    String create_pronoun_query() {
        String result;
        String doer = txt_pronoun_doer.getText(), done = txt_pronoun_done.getText(),
                possessor_pre = txt_pronoun_possessor_pre.getText(), possessor_pos = txt_pronoun_possessor_pos.getText();
        result = "call insert_conjugation_pronoun('" + doer + "','" + done + "','" + possessor_pre + "','" + possessor_pos + "');";
        return result;
    }

    void btn_pronoun_delete() {
        if (check_pronoun_feilds()) {
            Queries.remove(create_pronoun_query());
            btn_pronoun_clear();
            btn_save.setDisable(false);
        }
    }

    boolean check_pronoun_feilds() {
        return !txt_pronoun_doer.getText().isEmpty() & !txt_pronoun_done.getText().isEmpty() & !txt_pronoun_possessor_pos.getText().isEmpty() & !txt_pronoun_possessor_pre.getText().isEmpty();
    }

    /*
    ========================================
    Verb Insert Tab :-
    ========================================
     */

    void conjugate_verb() {
        String verb = txt_verb_infinitive.getText();
        if (verb.charAt(verb.length() - 1) == 's')
            verb += 'e';
        txt_verb_he_present_simple.setText(verb + "s");
        txt_verb_she_present_simple.setText(verb + "s");
        txt_verb_it_present_simple.setText(verb + "s");
        txt_verb_i_present_simple.setText(verb);
        txt_verb_you_present_simple.setText(verb);
        txt_verb_we_present_simple.setText(verb);
        txt_verb_they_present_simple.setText(verb);
        if (verb.charAt(verb.length() - 1) == 'e')
            verb = verb.substring(0, verb.length() - 1);
        txt_verb_he_present_continous.setText(verb + "ing");
        txt_verb_she_present_continous.setText(verb + "ing");
        txt_verb_it_present_continous.setText(verb + "ing");
        txt_verb_i_present_continous.setText(verb + "ing");
        txt_verb_you_present_continous.setText(verb + "ing");
        txt_verb_we_present_continous.setText(verb + "ing");
        txt_verb_they_present_continous.setText(verb + "ing");
        txt_verb_he_past.setText(verb + "ed");
        txt_verb_she_past.setText(verb + "ed");
        txt_verb_it_past.setText(verb + "ed");
        txt_verb_i_past.setText(verb + "ed");
        txt_verb_you_past.setText(verb + "ed");
        txt_verb_we_past.setText(verb + "ed");
        txt_verb_they_past.setText(verb + "ed");
        txt_verb_he_past_participle.setText(verb + "ed");
        txt_verb_she_past_participle.setText(verb + "ed");
        txt_verb_it_past_participle.setText(verb + "ed");
        txt_verb_i_past_participle.setText(verb + "ed");
        txt_verb_you_past_participle.setText(verb + "ed");
        txt_verb_we_past_participle.setText(verb + "ed");
        txt_verb_they_past_participle.setText(verb + "ed");
    }

    void enter_pressed_infinitive(KeyCode code) {
        if (code == KeyCode.ENTER) {
            text_validate(txt_verb_infinitive);
            conjugate_verb();
            btn_verb_insert();
        }
    }

    void enter_pressed_past(TextField txt, KeyCode code) {
        if (code == KeyCode.ENTER) {
            if (text_validate(txt)) {
                String verb = txt.getText();
                txt_verb_he_past.setText(verb);
                txt_verb_she_past.setText(verb);
                txt_verb_it_past.setText(verb);
                txt_verb_i_past.setText(verb);
                txt_verb_you_past.setText(verb);
                txt_verb_we_past.setText(verb);
                txt_verb_they_past.setText(verb);
            }
        }
    }

    void enter_pressed_past_participle(TextField txt, KeyCode code) {
        if (code == KeyCode.ENTER) {
            if (text_validate(txt)) {
                String verb = txt.getText();
                txt_verb_he_past_participle.setText(verb);
                txt_verb_she_past_participle.setText(verb);
                txt_verb_it_past_participle.setText(verb);
                txt_verb_i_past_participle.setText(verb);
                txt_verb_you_past_participle.setText(verb);
                txt_verb_we_past_participle.setText(verb);
                txt_verb_they_past_participle.setText(verb);
            }
        }
    }

    void enter_pressed_present_simple(TextField txt, KeyCode code) {
        if (code == KeyCode.ENTER) {
            if (text_validate(txt)) {
                String verb = txt.getText();
                txt_verb_he_present_simple.setText(verb);
                txt_verb_she_present_simple.setText(verb);
                txt_verb_it_present_simple.setText(verb);
                txt_verb_i_present_simple.setText(verb);
                txt_verb_you_present_simple.setText(verb);
                txt_verb_we_present_simple.setText(verb);
                txt_verb_they_present_simple.setText(verb);
            }
        }
    }

    void enter_pressed_present_continous(TextField txt, KeyCode code) {
        if (code == KeyCode.ENTER) {
            if (text_validate(txt)) {
                String verb = txt.getText();
                txt_verb_he_present_continous.setText(verb);
                txt_verb_she_present_continous.setText(verb);
                txt_verb_it_present_continous.setText(verb);
                txt_verb_i_present_continous.setText(verb);
                txt_verb_you_present_continous.setText(verb);
                txt_verb_we_present_continous.setText(verb);
                txt_verb_they_present_continous.setText(verb);
            }
        }
    }

    void btn_verb_clear() {
        txt_verb_infinitive.setText("");
        txt_verb_he_present_simple.setText("");
        txt_verb_he_present_continous.setText("");
        txt_verb_he_past.setText("");
        txt_verb_he_past_participle.setText("");
        txt_verb_she_present_simple.setText("");
        txt_verb_she_present_continous.setText("");
        txt_verb_she_past.setText("");
        txt_verb_she_past_participle.setText("");
        txt_verb_it_present_simple.setText("");
        txt_verb_it_present_continous.setText("");
        txt_verb_it_past.setText("");
        txt_verb_it_past_participle.setText("");
        txt_verb_i_present_simple.setText("");
        txt_verb_i_present_continous.setText("");
        txt_verb_i_past.setText("");
        txt_verb_i_past_participle.setText("");
        txt_verb_you_present_simple.setText("");
        txt_verb_you_present_continous.setText("");
        txt_verb_you_past.setText("");
        txt_verb_you_past_participle.setText("");
        txt_verb_we_present_simple.setText("");
        txt_verb_we_present_continous.setText("");
        txt_verb_we_past.setText("");
        txt_verb_we_past_participle.setText("");
        txt_verb_they_present_simple.setText("");
        txt_verb_they_present_continous.setText("");
        txt_verb_they_past.setText("");
        txt_verb_they_past_participle.setText("");
    }

    void btn_verb_insert() {
        if (check_verb_feilds()) {
            add_query(create_verb_queries());
            btn_verb_clear();
        }
    }

    void btn_verb_delete() {
        if (check_verb_feilds()) {
            Queries.removeAll(create_verb_queries());
            btn_verb_clear();
            btn_save.setDisable(false);
        }
    }

    boolean check_verb_feilds() {
        return !txt_verb_infinitive.getText().isEmpty() & !txt_verb_he_present_simple.getText().isEmpty() & !txt_verb_he_present_continous.getText().isEmpty() &
                !txt_verb_he_past.getText().isEmpty() & !txt_verb_he_past_participle.getText().isEmpty() & !txt_verb_she_present_simple.getText().isEmpty() & !txt_verb_she_present_continous.getText().isEmpty() &
                !txt_verb_she_past.getText().isEmpty() & !txt_verb_she_past_participle.getText().isEmpty() & !txt_verb_it_present_simple.getText().isEmpty() & !txt_verb_it_present_continous.getText().isEmpty() &
                !txt_verb_it_past.getText().isEmpty() & !txt_verb_it_past_participle.getText().isEmpty() & !txt_verb_i_present_simple.getText().isEmpty() & !txt_verb_i_present_continous.getText().isEmpty() &
                !txt_verb_i_past.getText().isEmpty() & !txt_verb_i_past_participle.getText().isEmpty() & !txt_verb_we_present_simple.getText().isEmpty() & !txt_verb_we_present_continous.getText().isEmpty() &
                !txt_verb_we_past.getText().isEmpty() & !txt_verb_we_past_participle.getText().isEmpty() & !txt_verb_they_present_simple.getText().isEmpty() & !txt_verb_they_present_continous.getText().isEmpty() &
                !txt_verb_they_past.getText().isEmpty() & !txt_verb_they_past_participle.getText().isEmpty() & !txt_verb_you_present_simple.getText().isEmpty() & !txt_verb_you_present_continous.getText().isEmpty() &
                !txt_verb_you_past.getText().isEmpty() & !txt_verb_you_past_participle.getText().isEmpty();
    }

    void add_type(ArrayList<String> result,String type,String infinitive,String past,String present_simple,String present_continous,String past_participle){
        if(!type.equals("verb")){
            result.add("call insert_verb('" + infinitive + "','" + type + "');");
            result.add("call insert_verb('" + past + "','" + type + "');");
            result.add("call insert_verb('" + present_simple + "','" + type + "');");
            result.add("call insert_verb('" + present_continous + "','" + type + "');");
            result.add("call insert_verb('" + past_participle + "','" + type + "');");
        }
    }

    String[] create_verb_queries() {
        ArrayList<String> result = new ArrayList<String>();
        String infinitive, present_simple, present_continous, past, past_participle,type = (String) chs_verb_type.getSelectionModel().getSelectedItem();
        infinitive = txt_verb_infinitive.getText();
        present_simple = txt_verb_he_present_simple.getText();
        present_continous = txt_verb_he_present_continous.getText();
        past = txt_verb_he_past.getText();
        past_participle = txt_verb_he_past_participle.getText();
        result.add("call insert_conjugation_verb('" + infinitive + "','he','" + past + "','" + present_simple + "','" + present_continous + "','" + past_participle + "');");
        add_type(result,type,infinitive,past,present_simple,present_continous,past_participle);

        present_simple = txt_verb_she_present_simple.getText();
        present_continous = txt_verb_she_present_continous.getText();
        past = txt_verb_she_past.getText();
        past_participle = txt_verb_she_past_participle.getText();
        result.add("call insert_conjugation_verb('" + infinitive + "','she','" + past + "','" + present_simple + "','" + present_continous + "','" + past_participle + "');");
        add_type(result,type,infinitive,past,present_simple,present_continous,past_participle);

        present_simple = txt_verb_it_present_simple.getText();
        present_continous = txt_verb_it_present_continous.getText();
        past = txt_verb_it_past.getText();
        past_participle = txt_verb_it_past_participle.getText();
        result.add("call insert_conjugation_verb('" + infinitive + "','it','" + past + "','" + present_simple + "','" + present_continous + "','" + past_participle + "');");
        add_type(result,type,infinitive,past,present_simple,present_continous,past_participle);

        present_simple = txt_verb_i_present_simple.getText();
        present_continous = txt_verb_i_present_continous.getText();
        past = txt_verb_i_past.getText();
        past_participle = txt_verb_i_past_participle.getText();
        result.add("call insert_conjugation_verb('" + infinitive + "','i','" + past + "','" + present_simple + "','" + present_continous + "','" + past_participle + "');");
        add_type(result,type,infinitive,past,present_simple,present_continous,past_participle);

        present_simple = txt_verb_you_present_simple.getText();
        present_continous = txt_verb_you_present_continous.getText();
        past = txt_verb_you_past.getText();
        past_participle = txt_verb_you_past_participle.getText();
        result.add("call insert_conjugation_verb('" + infinitive + "','you','" + past + "','" + present_simple + "','" + present_continous + "','" + past_participle + "');");
        add_type(result,type,infinitive,past,present_simple,present_continous,past_participle);

        present_simple = txt_verb_we_present_simple.getText();
        present_continous = txt_verb_we_present_continous.getText();
        past = txt_verb_we_past.getText();
        past_participle = txt_verb_we_past_participle.getText();
        result.add("call insert_conjugation_verb('" + infinitive + "','we','" + past + "','" + present_simple + "','" + present_continous + "','" + past_participle + "');");
        add_type(result,type,infinitive,past,present_simple,present_continous,past_participle);

        present_simple = txt_verb_they_present_simple.getText();
        present_continous = txt_verb_they_present_continous.getText();
        past = txt_verb_they_past.getText();
        past_participle = txt_verb_they_past_participle.getText();
        result.add("call insert_conjugation_verb('" + infinitive + "','they','" + past + "','" + present_simple + "','" + present_continous + "','" + past_participle + "');");
        add_type(result,type,infinitive,past,present_simple,present_continous,past_participle);

        return result.toArray(new String[result.size()]);
    }

    /*
    =======================================
    Adjective Insert Pane :-
    =======================================
     */

    void adjective_focus_changed() {
        text_validate(txt_adjective_adjective);
        conjugate_adjective();
    }

    void conjugate_adjective() {
        String adjective = txt_adjective_adjective.getText();
        if (adjective.length() > 2) {
            txt_adjective_negation.setText("un" + adjective);
            txt_adjective_comperative.setText(adjective + "er");
            txt_adjective_superlative.setText(adjective + "est");
            txt_adjective_adverb.setText(adjective + "ly");
        }
    }

    String create_adjective_queries() {
        String adjective = txt_adjective_adjective.getText(), negation = txt_adjective_negation.getText(), comperative = txt_adjective_comperative.getText(),
                superlative = txt_adjective_superlative.getText(), adverb = txt_adjective_adverb.getText();
        if (negation.isEmpty()) negation = "null";
        else negation = "'" + negation + "'";
        if (comperative.isEmpty()) comperative = "null";
        else comperative = "'" + comperative + "'";
        if (superlative.isEmpty()) superlative = "null";
        else superlative = "'" + superlative + "'";
        return "CALL insert_conjugation_adjective('" + adjective + "'," + comperative + "," + superlative + ",'" + adverb + "'," + negation + ");";
    }

    void adjective_enter_pressed(KeyCode code) {
        if (code == KeyCode.ENTER) {
            adjective_focus_changed();
            btn_adjective_insert();
            btn_clear();
        }
    }

    void btn_adjective_clear() {
        txt_adjective_adjective.setText("");
        txt_adjective_negation.setText("");
        txt_adjective_comperative.setText("");
        txt_adjective_superlative.setText("");
        txt_adjective_adverb.setText("");
    }

    void btn_adjective_delete() {
        if (check_adjective_feilds()) {
            Queries.removeAll(create_adjective_queries());
            btn_adjective_clear();
        } else {
            try {
                Message_Box a = new Message_Box("Empty Feilds");
                a.show();
            } catch (Exception e) {
            }
        }
    }

    void btn_adjective_insert() {
        if (check_adjective_feilds()) {
            add_query(create_adjective_queries());
            btn_adjective_clear();
        } else {
            try {
                Message_Box a = new Message_Box("Empty Feilds");
                a.show();
            } catch (Exception e) {
            }
        }
    }

    boolean check_adjective_feilds() {
        return !(txt_adjective_adjective.getText().isEmpty()) & ((!txt_adjective_comperative.getText().isEmpty()) |
                !(txt_adjective_superlative.getText().isEmpty()) | !(txt_adjective_adverb.getText().isEmpty()) |
                !(txt_adjective_negation.getText().isEmpty()));
    }

    /*
    =========================================
    Infinitive Insert Pane :-
    =========================================
     */

    void conjugate_infinitive() {
        String infinitive = txt_infinitive_infinitive.getText();
        if (infinitive.length() > 1) {
            if (infinitive.endsWith("e")) infinitive = infinitive.substring(0, infinitive.length() - 1);
            txt_infinitive_doer.setText(infinitive + "er");
            txt_infinitive_done.setText(infinitive + "ed");
            txt_infinitive_doable.setText(infinitive + "able");
            if (!infinitive.endsWith("e")) infinitive += "e";
            txt_infinitive_dofull.setText(infinitive + "full");
            txt_infinitive_doless.setText(infinitive + "less");
        }
    }

    void focus_changed_infinitive() {
        text_validate(txt_infinitive_infinitive);
        conjugate_infinitive();
    }

    String create_infinitive_query() {
        String infinitive = txt_infinitive_infinitive.getText(), doer = txt_infinitive_doer.getText(), done = txt_infinitive_done.getText(),
                doable = txt_infinitive_doable.getText(), dofull = txt_infinitive_dofull.getText(), doless = txt_infinitive_doless.getText();
        if (doable.equals("")) doable = "null";
        else doable = "'" + doable + "'";
        if (dofull.equals("")) dofull = "null";
        else dofull = "'" + dofull + "'";
        if (doless.equals("")) doless = "null";
        else doless = "'" + doless + "'";
        return "CALL insert_conjugation_infinitive_adjective('" + infinitive + "','" + done + "','" + doer + "'," + doable + "," + dofull + "," + doless + ");";
    }

    void btn_infinitive_clear() {
        txt_infinitive_infinitive.setText("");
        txt_infinitive_doer.setText("");
        txt_infinitive_done.setText("");
        txt_infinitive_doable.setText("");
        txt_infinitive_dofull.setText("");
        txt_infinitive_doless.setText("");
    }

    void btn_infinitive_delete() {
        if (check_infinitive_feilds()) {
            Queries.remove(create_infinitive_query());
            btn_infinitive_clear();
        } else {
            try {
                Message_Box a = new Message_Box("Empty Feilds");
                a.show();
            } catch (Exception e) {
            }
        }
    }

    void btn_infinitive_insert() {
        if (check_infinitive_feilds()) {
            add_query(create_infinitive_query());
            btn_infinitive_clear();
        } else {
            try {
                Message_Box a = new Message_Box("Empty Feilds");
                a.show();
            } catch (Exception e) {
            }
        }
    }

    boolean check_infinitive_feilds() {
        return (!txt_infinitive_infinitive.getText().isEmpty()) & (!txt_infinitive_doer.getText().isEmpty()) & (!txt_infinitive_done.getText().isEmpty());
    }

    /*
    =========================================
    Other Insert Pane :-
    =========================================
     */

    void btn_other_clear() {
        txt_other_conjenctive.setText("");
        txt_other_person.setText("");
        txt_other_noun.setText("");
    }

    void btn_other_delete() {
        Queries.removeAll(create_other_query());
        btn_other_clear();
    }

    void btn_other_insert() {
        add_query(create_other_query());
        btn_other_clear();
    }

    String[] create_other_query() {
        ArrayList<String> result = new ArrayList<>();
        String person = txt_other_person.getText(), person_t = (String) chs_other_person_t.getSelectionModel().getSelectedItem(),
                conjenctive = txt_other_conjenctive.getText(), conjenctive_t = (String) chs_other_conjenctive_t.getSelectionModel().getSelectedItem(),
                noun = txt_other_noun.getText();
        if (!person.isEmpty()) result.add("CALL insert_person('" + person + "','" + person_t + "');");
        if (!conjenctive.isEmpty()) result.add("CALL insert_link('" + conjenctive + "','" + conjenctive_t + "');");
        if (!noun.isEmpty()) result.add("CALL insert_noun('" + noun + "');");
        return result.toArray(new String[result.size()]);
    }

    void other_enter_pressed(KeyCode code, TextField txt) {
        if (code == KeyCode.ENTER) {
            text_validate(txt);
            btn_other_insert();
        }
    }

    /*
    ========================================
    Queries Pane :-
    ========================================
     */

    void btn_delete() {
        Queries.removeAll(((ListView) scene.lookup("#lst_statments")).getSelectionModel().getSelectedItems());
        handle_btns();
        btn_save.setDisable(false);
    }

    void btn_clear() {
        Queries.clear();
        btn_delete.setDisable(true);
        btn_clear.setDisable(true);
        btn_execute.setDisable(true);
        btn_save.setDisable(false);
    }

    void btn_save() {
        try {
            Script_file.delete();
            Script_file.createNewFile();
            BufferedWriter writer = new BufferedWriter(new FileWriter(Script_file));
            for (String s : Queries) {
                writer.write(s);
                writer.newLine();
            }
            writer.close();
            btn_save.setDisable(true);
        } catch (Exception e) {
            storage_error();
        }
    }

    void btn_execute() {
        try {
            Execute_Screen a = new Execute_Screen(Queries.toArray(new String[Queries.size()]));
            a.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void handle_btns() {
        if (Queries.isEmpty()) {
            btn_delete.setDisable(true);
            btn_execute.setDisable(true);
            btn_clear.setDisable(true);
        } else {
            if (lstv_Queries.getSelectionModel().getSelectedItem() != null)
                btn_delete.setDisable(false);
            else
                btn_delete.setDisable(true);
            btn_execute.setDisable(false);
            btn_clear.setDisable(false);
        }
    }
}