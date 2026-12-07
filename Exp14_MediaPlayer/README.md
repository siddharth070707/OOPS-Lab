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

### Test Case 1: Startup load of bundled sample audio

- **Input:** Launch inside `Exp14_MediaPlayer` with `media/sample_tone.wav`
- **Expected Output:** `Status: Ready (sample_tone.wav)`
- **Actual Output:** `Status: Ready (sample_tone.wav)`
- **Status:** PASS

![Test Case 1](output/tc01.png)

### Test Case 2: Start playback with Play button

- **Input:** Action: Click `Play`
- **Expected Output:** `Status: Playing`
- **Actual Output:** `Status: Playing`
- **Status:** PASS

![Test Case 2](output/tc02.png)

### Test Case 3: Playback progression and seek slider advance

- **Input:** Wait 1.0s during playback
- **Expected Output:** `Status: Playing (slider advances)`
- **Actual Output:** `Status: Playing`
- **Status:** PASS

![Test Case 3](output/tc03.png)

### Test Case 4: Pause active playback

- **Input:** Action: Click `Pause`
- **Expected Output:** `Status: Paused`
- **Actual Output:** `Status: Paused`
- **Status:** PASS

![Test Case 4](output/tc04.png)

### Test Case 5: Resume playback from paused state

- **Input:** Action: Click `Play`
- **Expected Output:** `Status: Playing`
- **Actual Output:** `Status: Playing`
- **Status:** PASS

![Test Case 5](output/tc05.png)

### Test Case 6: Pause when already paused (idempotent guard)

- **Input:** Action: Click `Pause` while paused
- **Expected Output:** `Status: Paused`
- **Actual Output:** `Status: Paused`
- **Status:** PASS

![Test Case 6](output/tc06.png)

### Test Case 7: Stop playback

- **Input:** Action: Click `Stop`
- **Expected Output:** `Status: Stopped`
- **Actual Output:** `Status: Stopped`
- **Status:** PASS

![Test Case 7](output/tc07.png)

### Test Case 8: Replay after Stop

- **Input:** Action: Click `Play` after Stop
- **Expected Output:** `Status: Playing`
- **Actual Output:** `Status: Playing`
- **Status:** PASS

![Test Case 8](output/tc08.png)

### Test Case 9: End-of-media completion at track end

- **Input:** Wait for 3.0s audio track to finish
- **Expected Output:** `Status: Completed`
- **Actual Output:** `Status: Completed`
- **Status:** PASS

![Test Case 9](output/tc09.png)

### Test Case 10: Launch without default relative audio file

- **Input:** Launch from directory lacking `media/sample_tone.wav`
- **Expected Output:** `Status: No file loaded`
- **Actual Output:** `Status: No file loaded`
- **Status:** PASS

![Test Case 10](output/tc10.png)

## How to Run

- Maven / Eclipse m2e: Import via **File -> Import -> Maven -> Existing Maven Projects** (`pom.xml` provides JavaFX 21.0.5).
- If running the main class directly in Eclipse instead of `mvn javafx:run`, add `--module-path /path/to/javafx/lib --add-modules javafx.controls,javafx.media` to VM arguments.

```bash
mvn compile javafx:run
```
