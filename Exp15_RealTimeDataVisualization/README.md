# Exp 15 - Real-time data visualization (JavaFX)

## Program

```java
// Veerla Nikhil Siddharth
// 2117250020503

import com.sun.management.OperatingSystemMXBean;
import java.lang.management.ManagementFactory;
import javafx.animation.*; import javafx.application.*; import javafx.scene.*;
import javafx.scene.chart.*; import javafx.scene.control.*; import javafx.scene.layout.*;
import javafx.stage.*; import javafx.util.*;

public class Task1 {
    public static void main(String[] a) { Application.launch(App.class, a); }

    public static class App extends Application {
        int n = 1;
        boolean fail = false;
        OperatingSystemMXBean os =
            (OperatingSystemMXBean) ManagementFactory.getOperatingSystemMXBean();

         public void start(Stage s) {
             Label nm = new Label("Veerla Nikhil Siddharth - 2117250020503"), st = new Label("Status: Stopped");
             LineChart<Number,Number> c = new LineChart<>(new NumberAxis(), new NumberAxis(0,100,10));
             c.setTitle("Live CPU and Memory Usage"); c.setCreateSymbols(false);
             XYChart.Series<Number,Number> p = new XYChart.Series<>(); p.setName("CPU %");
             XYChart.Series<Number,Number> q = new XYChart.Series<>(); q.setName("Memory %");
             c.getData().add(p);
             c.getData().add(q);

              Timeline t = new Timeline();
              t.getKeyFrames().add(new KeyFrame(Duration.seconds(1), e -> {
                   try {
                       if (fail) throw new RuntimeException();
                       Runtime r = Runtime.getRuntime();
                       double x = os.getCpuLoad() * 100; x = x < 0 ? 0 : Math.round(x * 10) / 10.0;
                       double y = Math.round((r.totalMemory()-r.freeMemory())*1000.0/r.maxMemory())/10.0;
                       p.getData().add(new XYChart.Data<>(n, x));
                       q.getData().add(new XYChart.Data<>(n, y));
                       if (p.getData().size() > 20) { p.getData().remove(0); q.getData().remove(0); }
                       st.setText("Status: Running | CPU = " + x + "%, Memory = " + y + "%");
                       n++;
                   } catch (Exception ex) { t.stop(); st.setText("Error: Unable to retrieve data."); }
              }));
              t.setCycleCount(Timeline.INDEFINITE);

              Button b1 = new Button("Start"), b2 = new Button("Pause"), b3 = new Button("Stop");
              b1.setOnAction(e -> { t.play(); st.setText("Status: Running"); });
              b2.setOnAction(e -> { t.pause(); st.setText("Status: Paused"); });
              b3.setOnAction(e -> { t.stop(); p.getData().clear(); q.getData().clear(); n = 1;
                                    st.setText("Status: Stopped"); });

              HBox h = new HBox(10, b1, b2, b3); h.setStyle("-fx-alignment:center;");
              VBox v = new VBox(10, nm, c, h, st); v.setStyle("-fx-padding:15;-fx-alignment:center;");
              s.setOnCloseRequest(e -> t.stop());
              s.setTitle("Real-Time Data Visualization");
              s.setScene(new Scene(v, 700, 500)); s.show();
         }
    }
}
```

## Output

### Output 1 (Live CPU and Memory Chart)

![Output 1 (Live CPU and Memory Chart)](output/gui_output.png)

## How to Run

- Maven / Eclipse m2e: Import via **File -> Import -> Maven -> Existing Maven Projects** (`pom.xml` provides JavaFX 21.0.5).
- If running the main class directly in Eclipse instead of `mvn javafx:run`, add `--module-path /path/to/javafx/lib --add-modules javafx.controls` to VM arguments.

```bash
mvn compile javafx:run
```
