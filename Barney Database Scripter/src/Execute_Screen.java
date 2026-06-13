import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Execute_Screen extends Stage {
    String[] Queries;
    Thread Executer_thread;
    Execution_State_Class execution_state;
    Timeline thread_connector;
    Scene scene;

    public Execute_Screen(String[] queries) throws Exception {
        Queries = queries;
        scene = new Scene(FXMLLoader.load(getClass().getResource("Execute_Screen.fxml")));
        setScene(scene);
        setTitle("Execute Commands");
        setResizable(false);
        load_controls();
        setOnCloseRequest(event -> {
            if(Executer_thread != null){
                if(Executer_thread.isAlive()){
                    btn_stop();
                }
            }
        });
    }

    void load_controls(){
        ((Button)scene.lookup("#btn_cancel")).setOnAction(event -> btn_cancel());
        ((Button)scene.lookup("#btn_execute")).setOnAction(event -> btn_execute());
        ((Button)scene.lookup("#btn_stop")).setOnAction(event -> btn_stop());
    }

    /*
    ==================================
    Execution Algorithms :-
    ==================================
     */

    void Execute(String db_name,String db_username,String db_password){
        execution_state = new Execution_State_Class();
        try{
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost/" + db_name,db_username,db_password);
            Statement statement = con.createStatement();
            execution_state.state = State_enum.executing;
            for(int i=0;i<Queries.length;i++){
                statement.execute(Queries[i]);
                execution_state.current_query = i;
                execution_state.Progress = ((double)(i+1))/(double)Queries.length;
                if(execution_state.terminate)i = Queries.length;
            }
            execution_state.state = State_enum.succeed;
            con.close();
            statement.close();
        }catch (Exception e){
            execution_state.state = State_enum.failed;
        }
    }
    class Execution_State_Class{
        State_enum state;
        double Progress;
        int current_query;
        boolean terminate;
        public Execution_State_Class(){
            state = State_enum.sleep;
            Progress = 0;
            current_query = 0;
            terminate = false;
        }
    }
    enum State_enum {sleep,executing,failed,succeed}

    /*
    =========================================
    Controls :-
    =========================================
     */
    void btn_cancel(){
        this.close();
    }
    void btn_stop(){
        execution_state.terminate = true;
    }
    void btn_execute(){
        String db_name = ((TextField)scene.lookup("#txt_db_name")).getText(),
                username = ((TextField)scene.lookup("#txt_username")).getText(),
                password = ((TextField)scene.lookup("#txt_password")).getText();
        Executer_thread = new Thread(() -> Execute(db_name,username,password));
        Executer_thread.start();
        thread_connector = new Timeline(new KeyFrame(Duration.millis(100),ae -> {
            ((ProgressBar)scene.lookup("#prgrs_progress")).setProgress((double) execution_state.Progress);
            ((Label)scene.lookup("#txt_current")).setText(Queries[execution_state.current_query]);
            ((Label)scene.lookup("#txt_progress")).setText((execution_state.current_query + 1) + " / " + Queries.length);
            if(execution_state.state == State_enum.succeed | execution_state.state == State_enum.failed){
                thread_connector.stop();
                scene.lookup("#btn_stop").setDisable(true);
                scene.lookup("#btn_execute").setDisable(false);
                scene.lookup("#btn_cancel").setDisable(false);
                if(execution_state.state == State_enum.failed){
                    try{
                        Message_Box a = new Message_Box("Execution Failed");
                        a.show();
                    }catch (Exception e){}
                }
            }
        }));
        thread_connector.setCycleCount(Animation.INDEFINITE);
        thread_connector.play();
        scene.lookup("#btn_stop").setDisable(false);
        scene.lookup("#btn_execute").setDisable(true);
        scene.lookup("#btn_cancel").setDisable(true);
    }
}
