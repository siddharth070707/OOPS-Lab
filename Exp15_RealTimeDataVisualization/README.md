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

### Test Case 1: Initial launch state

- **Input:** Launch application
- **Expected Output:** `Status: Stopped (empty chart)`
- **Actual Output:** `Status: Stopped`
- **Status:** PASS

![Test Case 1](output/tc01.png)

### Test Case 2: Pause before Start edge case

- **Input:** Action: Click `Pause` while stopped
- **Expected Output:** `Status: Paused (no error)`
- **Actual Output:** `Status: Paused`
- **Status:** PASS

![Test Case 2](output/tc02.png)

### Test Case 3: Start live monitoring

- **Input:** Action: Click `Start`
- **Expected Output:** `Status: Running`
- **Actual Output:** `Status: Running`
- **Status:** PASS

![Test Case 3](output/tc03.png)

### Test Case 4: Live CPU and Memory sample plotted (2.6s)

- **Input:** Wait 2.6s after Start
- **Expected Output:** `Status: Running | CPU = <val>%, Memory = <val>%`
- **Actual Output:** `Status: Running | CPU = 45.6%, Memory = 1.8%`
- **Status:** PASS

![Test Case 4](output/tc04.png)

### Test Case 5: Multi-point real-time chart progression (4.8s)

- **Input:** Wait additional 2.2s
- **Expected Output:** `Status: Running | CPU = <val>%, Memory = <val>% (multiple points)`
- **Actual Output:** `Status: Running | CPU = 42.2%, Memory = 2.5%`
- **Status:** PASS

![Test Case 5](output/tc05.png)

### Test Case 6: Pause mid-monitoring preserving chart points

- **Input:** Action: Click `Pause`
- **Expected Output:** `Status: Paused`
- **Actual Output:** `Status: Paused`
- **Status:** PASS

![Test Case 6](output/tc06.png)

### Test Case 7: Resume monitoring after Pause

- **Input:** Action: Click `Start` and wait 1.5s
- **Expected Output:** `Status: Running | CPU = <val>%, Memory = <val>%`
- **Actual Output:** `Status: Running | CPU = 26.1%, Memory = 3.2%`
- **Status:** PASS

![Test Case 7](output/tc07.png)

### Test Case 8: Stop monitoring and clear chart series

- **Input:** Action: Click `Stop`
- **Expected Output:** `Status: Stopped (series cleared)`
- **Actual Output:** `Status: Stopped`
- **Status:** PASS

![Test Case 8](output/tc08.png)

### Test Case 9: Restart fresh series after Stop

- **Input:** Action: Click `Start` and wait 2.5s
- **Expected Output:** `Status: Running | CPU = <val>%, Memory = <val>%`
- **Actual Output:** `Status: Running | CPU = 17.8%, Memory = 1.0%`
- **Status:** PASS

![Test Case 9](output/tc09.png)

### Test Case 10: Simulated metric retrieval failure (`fail = true`)

- **Input:** Set `fail = true` -> Click `Start`
- **Expected Output:** `Error: Unable to retrieve data.`
- **Actual Output:** `Error: Unable to retrieve data.`
- **Status:** PASS

![Test Case 10](output/tc10.png)

## How to Run

- Maven / Eclipse m2e: Import via **File -> Import -> Maven -> Existing Maven Projects** (`pom.xml` provides JavaFX 21.0.5).
- If running the main class directly in Eclipse instead of `mvn javafx:run`, add `--module-path /path/to/javafx/lib --add-modules javafx.controls` to VM arguments.

```bash
mvn compile javafx:run
```
