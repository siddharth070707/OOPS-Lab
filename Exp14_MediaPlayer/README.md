# Exp 14 - Media Player (JavaFX)

JavaFX audio/media player featuring Play, Pause, Stop buttons and a seek slider.

## Files
- [`src/programs/Task10.java`](src/programs/Task10.java)

## Compile & Run

```bash
javac --module-path /path/to/javafx/lib --add-modules javafx.controls,javafx.media -d out src/programs/Task10.java
java --module-path /path/to/javafx/lib --add-modules javafx.controls,javafx.media -cp out programs.Task10
```

> **Note:** Requires JavaFX SDK (`javafx.controls`, `javafx.media`) and a valid local audio file path (configured in `FILE`).
