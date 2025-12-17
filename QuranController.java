import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.event.ActionEvent;
import javafx.scene.input.MouseEvent;

public class QuranController {

    // ===== فتح الفاتحة (ضغط بالماوس على Text أو Pane) =====
   @FXML
    private void openFatiha(MouseEvent event) {
        // نمرر اسم ملف FXML المشترك (يفترض أنه surah_view.fxml) + رقم السورة ورابط الصوت
        openPage("surah_view.fxml", 1, "https://example.com/fatiha.mp3", "سورة الفاتحة", event); 
    }

    @FXML
    private void openBaqarah(MouseEvent event) {
        // نمرر اسم ملف FXML المشترك + رقم السورة ورابط الصوت
        openPage("surah_view.fxml", 2, "https://example.com/baqarah.mp3", "سورة البقرة", event);
    }
    
    // ===== دالة مساعدة =====
    private void openPage(String fxml, int surahNumber, String audioUrl, String title, MouseEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(fxml)
            );
            
            // **خطوة إضافية مهمة: loader.load() يقرأ FXML وينشئ المشهد والمتحكم**
            Scene scene = new Scene(loader.load(), 1200, 800);

            // **خطوة 3: الحصول على المتحكم بعد عملية التحميل (LOAD)**
            QuranSurahController controller = loader.getController();
            
            // **خطوة 4: استدعاء دالة initData لتغذية المتحكم بالبيانات**
            if (controller != null) {
                controller.initData(surahNumber, audioUrl);
            }

            Stage stage = (Stage) ((Node) event.getSource())
                    .getScene().getWindow();

            stage.setScene(scene);
            stage.setTitle(title);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
