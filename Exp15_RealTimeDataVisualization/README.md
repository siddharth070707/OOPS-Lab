# Experiment 15: Real-Time Data Visualization (JavaFX)

## Aim
Write a JavaFX application that plots live CPU and JVM memory usage in real time.

## Program Description
Uses `com.sun.management.OperatingSystemMXBean` and `Runtime` inside a 1-second `Timeline` `KeyFrame` to update a two-series `LineChart` (`CPU %` and `Memory %`) with **Start**, **Pause**, and **Stop** controls.

## Source Code & Configuration
- [`src/Task1.java`](src/Task1.java)
- [`pom.xml`](pom.xml) (configures `javafx-controls` and `javafx-maven-plugin`)

## Required Dependencies
- JDK 21+ (`jdk.management` for `com.sun.management.OperatingSystemMXBean`)
- Apache Maven 3.9+ (automatically downloads OpenJFX `javafx-controls`)
- Graphical display environment

## Compilation and Execution

### Using Maven (Recommended)
```bash
mvn compile javafx:run
```

### Using Eclipse IDE
- **Maven import:** `File` → `Import...` → `Maven` → `Existing Maven Projects` → select `Exp15_RealTimeDataVisualization`, then run goal `javafx:run`.
- **Plain Java import:** `File` → `Import...` → `General` → `Existing Projects into Workspace`, configure the `JavaFX` User Library, and pass `--module-path /path/to/javafx/lib --add-modules javafx.controls` in Run Configuration VM arguments.

## Output
Saved in [`output/gui_output.png`](output/gui_output.png):

![Experiment 15 Output](output/gui_output.png)
