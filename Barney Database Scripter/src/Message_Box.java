import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class Message_Box extends Stage {
    public Message_Box(String Message) throws Exception{
        setScene(new Scene(FXMLLoader.load(getClass().getResource("Message_Box.fxml"))));
        setResizable(false);
        setTitle("Error");
        ((Label)getScene().lookup("#message")).setText(Message);
        ((Button)getScene().lookup("#ok")).setOnAction(event -> this.close());
    }
}
