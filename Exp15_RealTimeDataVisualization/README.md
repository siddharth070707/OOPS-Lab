# Experiment 15: Real-Time Data Visualization (JavaFX)

## Aim
Write a JavaFX application that plots live CPU and JVM memory usage in real time.

## Program Description
Uses `com.sun.management.OperatingSystemMXBean` and `Runtime` inside a 1-second `Timeline` `KeyFrame` to update a two-series `LineChart` (`CPU %` and `Memory %`) with Start, Pause, and Stop controls.

## Source Code
- [`src/Task1.java`](src/Task1.java)

## Required Dependencies
- **JavaFX SDK** (`javafx.controls`) + `jdk.management` (`com.sun.management.OperatingSystemMXBean`)

## Compilation and Execution
```bash
javac --module-path /path/to/javafx/lib --add-modules javafx.controls -d bin src/Task1.java
java --module-path /path/to/javafx/lib --add-modules javafx.controls -cp bin Task1
```

## Output
Saved in [`output/gui_output.png`](output/gui_output.png):

![Experiment 15 Output](output/gui_output.png)
