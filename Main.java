import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
            getClass().getResource("home.fxml")
        );

        Scene scene = new Scene(loader.load(), 500, 600,Color.BEIGE);
        
        stage.setTitle("Quran App");
        stage.setScene(scene);
        stage.setWidth(420);
        stage.setHeight(650);
        stage.setResizable(false); 
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
