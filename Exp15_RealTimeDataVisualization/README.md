# Exp 15 - Real-Time Data Visualization (JavaFX)

JavaFX LineChart displaying live CPU and JVM memory usage updated every second via `OperatingSystemMXBean` and `Timeline`.

## Files
- [`src/Task1.java`](src/Task1.java)

## Compile & Run

```bash
javac --module-path /path/to/javafx/lib --add-modules javafx.controls -d out src/Task1.java
java --module-path /path/to/javafx/lib --add-modules javafx.controls -cp out Task1
```

> **Note:** Requires JavaFX SDK (`javafx.controls`).
