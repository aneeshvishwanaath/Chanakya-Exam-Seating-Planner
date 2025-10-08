import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class TestFX extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Test JavaFX");
        primaryStage.setScene(new Scene(new Label("Hello JavaFX!"), 400, 200));
        primaryStage.show();
    }
}