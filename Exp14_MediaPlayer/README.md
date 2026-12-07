# Exp 14 - Media player (JavaFX)

## Program

```java
// Veerla Nikhil Siddharth
// 2117250020503

package programs;

import java.io.File;
import javafx.application.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.media.*;
import javafx.stage.*;
import javafx.util.*;

public class Task10 extends Application {
    static final String DEFAULT_FILE = "media/sample_tone.wav";
    MediaPlayer mp;

    private void loadMedia(File file, Label st, Slider sl, MediaView mv) {
        if (mp != null) {
            mp.stop();
            mp.dispose();
        }
        try {
            Media m = new Media(file.toURI().toString());
            mp = new MediaPlayer(m);
            mv.setMediaPlayer(mp);
            mv.setFitWidth(400);
            mp.setOnError(() -> st.setText("Error: " + mp.getError().getMessage()));
            mp.setOnReady(() -> {
                sl.setMax(m.getDuration().toSeconds());
                st.setText("Status: Ready (" + file.getName() + ")");
            });
            mp.setOnEndOfMedia(() -> st.setText("Status: Completed"));
            mp.currentTimeProperty().addListener((o, x, y) -> {
                if (!sl.isValueChanging()) sl.setValue(y.toSeconds());
            });
            sl.setOnMouseReleased(e -> {
                if (mp != null) mp.seek(Duration.seconds(sl.getValue()));
            });
        } catch (Exception e) {
            st.setText("Error: Unable to load media file.");
        }
    }

    public void start(Stage s) {
        Label ti = new Label("Basic Media Player");
        Label st = new Label("Status: No file loaded");
        Slider sl = new Slider();
        MediaView mv = new MediaView();
        Button b0 = new Button("Open File");
        Button b1 = new Button("Play"), b2 = new Button("Pause"), b3 = new Button("Stop");

        File defaultAudio = new File(DEFAULT_FILE);
        if (defaultAudio.exists()) {
            loadMedia(defaultAudio, st, sl, mv);
        }

        b0.setOnAction(e -> {
            FileChooser fc = new FileChooser();
            fc.setTitle("Select Audio/Media File");
            fc.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Audio/Media Files", "*.wav", "*.mp3", "*.aac", "*.m4a", "*.mp4")
            );
            File chosen = fc.showOpenDialog(s);
            if (chosen != null) {
                loadMedia(chosen, st, sl, mv);
            }
        });

        b1.setOnAction(e -> { if (mp != null) { mp.play(); st.setText("Status: Playing"); } });
        b2.setOnAction(e -> {
            if (mp != null && mp.getStatus() == MediaPlayer.Status.PLAYING) {
                mp.pause(); st.setText("Status: Paused");
            }
        });
        b3.setOnAction(e -> { if (mp != null) { mp.stop(); st.setText("Status: Stopped"); } });

        HBox h = new HBox(10, b0, b1, b2, b3); h.setStyle("-fx-alignment:center;");
        VBox v = new VBox(12, ti, mv, sl, h, st);
        v.setStyle("-fx-padding:20;-fx-alignment:center;");

        s.setTitle("Media Player - Veerla Nikhil Siddharth - 2117250020503");
        s.setScene(new Scene(v, 460, 400));
        s.show();
    }

    public static void main(String[] a) { launch(a); }
}
```

## Output

### Output 1 (Playing media/sample_tone.wav)

![Output 1 (Playing media/sample_tone.wav)](output/gui_output.png)

## How to Run

- Maven / Eclipse m2e: Import via **File -> Import -> Maven -> Existing Maven Projects** (`pom.xml` provides JavaFX 21.0.5).
- If running the main class directly in Eclipse instead of `mvn javafx:run`, add `--module-path /path/to/javafx/lib --add-modules javafx.controls,javafx.media` to VM arguments.

```bash
mvn compile javafx:run
```
