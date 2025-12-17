import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.event.ActionEvent;
import javafx.scene.input.MouseEvent;

public class HomeController {

    @FXML
    private void openQuran(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("quran.fxml"));

            Scene scene = new Scene(loader.load(), 900, 600);

            Stage stage = (Stage) ((Node) event.getSource())
                    .getScene().getWindow();

            stage.setScene(scene);
            stage.setTitle("القرآن الكريم");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
