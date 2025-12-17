import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.text.TextFlow;
import javafx.scene.text.Text;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.scene.input.MouseEvent;
import javafx.event.ActionEvent;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.google.gson.*;

public class QuranSurahController {

    @FXML
    private TextFlow textFlow;

    @FXML
    private Button backButton;

    @FXML
    private Button playButton;

    private MediaPlayer mediaPlayer;

    private String audioUrl; // رابط صوت السورة

    private int surahNumber; // رقم السورة لتحديد API
    
   // private Text surahTitleText;
private Font surahFont;
private Font ayahFont;

private void loadFonts() {
    surahFont = Font.loadFont(
        getClass().getResourceAsStream("/fonts/UthmanicHafs.ttf"), 
        40
    );

    ayahFont = Font.loadFont(
        getClass().getResourceAsStream("/fonts/UthmanicHafs.ttf"), 
        30
    );
}

    public void initData(int surahNumber, String audioUrl) {
        this.surahNumber = surahNumber;
        this.audioUrl = audioUrl;
        loadFonts();
        loadSurah();
        setupAudio();
        
    }

    private void loadSurah() {
    textFlow.getChildren().clear();
    try {
        HttpClient client = HttpClient.newHttpClient();
        
        // **السطر الجديد للتحقق:**
       String url = "http://api.alquran.cloud/v1/surah/" + surahNumber + "/ar.asad"; 
System.out.println("Attempting to load URL: " + url);// <-- اطباعته في الكونسول
        
        HttpRequest versesRequest = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();
HttpResponse<String> response = client.send(versesRequest, HttpResponse.BodyHandlers.ofString());
int statusCode = response.statusCode(); // **إضافة هذا السطر**

if (statusCode != 200) {
    System.err.println("API Request Failed. Status Code: " + statusCode);
    // **تعديل رسالة الخطأ لتظهر الرمز**
    textFlow.getChildren().add(new Text("عذراً، فشل تحميل الآيات. رمز الحالة: " + statusCode)); 
    return;
}

        String responseBody = response.body();

        // **التحقق من أن الرد ليس فارغاً (الخطوة 2)**
        if (responseBody == null || responseBody.isEmpty()) {
            System.err.println("API Request returned empty body.");
            textFlow.getChildren().add(new Text("عذراً، الرد من الخادم فارغ."));
            return;
        }

        // **الآن قم بالتحليل بأمان (الخطوة 3 - سطر 52 سابقاً)**
       JsonObject dataObject = JsonParser.parseString(responseBody).getAsJsonObject().getAsJsonObject("data");
       String surahNameArabic = dataObject.get("name").getAsString();
JsonArray verses = dataObject.getAsJsonArray("ayahs"); // <-- اسم المصفوفة هو "ayahs" وليس "data"
 // اسم السورة بالعربي
       // surahTitleText.setText(surahNameArabic); // تعيين الاسم العربي
Text surahTitle = new Text("\n" + surahNameArabic + "\n\n");
surahTitle.setFont(surahFont);
surahTitle.setStyle("-fx-fill: #5a3e1b;");

textFlow.getChildren().add(surahTitle);// الآن يمكنك التكرار على الآيات
for (JsonElement v : verses) {
    JsonObject ayah = v.getAsJsonObject();
    
    // **التصحيح 3: استخدام اسم الحقل 'text' و 'number' في API الجديد**
    String text = ayah.get("text").getAsString(); 
    int ayahNumber = ayah.get("number").getAsInt(); 

    Text ayahNum = new Text("﴿" + ayahNumber + "﴾ ");
    ayahNum.setFont(Font.font("Traditional Arabic", 18));
    ayahNum.setStyle("-fx-fill: #8b6b3d;");
    // ... (بقية منطق الخطوط لديك) ...
    Text ayahText = new Text(text + "  ");
    ayahText.setFont(ayahFont);
    ayahText.setStyle("-fx-fill: #2b2b2b;");
    textFlow.getChildren().addAll(ayahNum, ayahText);
}

        // ... (بقية منطق تحميل الآيات)

    } catch (Exception e) {
        e.printStackTrace();
        // إظهار رسالة عامة للمستخدم
        textFlow.getChildren().add(new Text("حدث خطأ غير متوقع أثناء معالجة البيانات."));
    }
    
}
    private void setupAudio() {
        if (audioUrl != null && !audioUrl.isEmpty()) {
            Media media = new Media(audioUrl);
            mediaPlayer = new MediaPlayer(media);

            playButton.setOnAction(e -> {
                if (mediaPlayer.getStatus() == MediaPlayer.Status.PLAYING) {
                    mediaPlayer.pause();
                    playButton.setText("▶ تشغيل");
                } else {
                    mediaPlayer.play();
                    playButton.setText("⏸ إيقاف");
                }
            });
        } else {
            playButton.setDisable(true);
        }
    }

    @FXML
    private void goBack(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close(); // ممكن تعملي load للصفحة الرئيسية بدل الإغلاق
    }
}
