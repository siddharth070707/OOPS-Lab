# Experiment 14: Media Player (JavaFX)

## Aim
Write a JavaFX desktop media player with playback controls and a seek slider.

## Program Description
Extends `javafx.application.Application` to load an audio/media file via `Media` and `MediaPlayer`, providing Play, Pause, and Stop buttons, a `Slider` synced to playback time, and error status reporting.

## Source Code
- [`src/programs/Task10.java`](src/programs/Task10.java)

## Required Dependencies
- **JavaFX SDK** (`javafx.controls`, `javafx.media`) + an accessible local media file at the path configured in `FILE`

## Compilation and Execution
```bash
javac --module-path /path/to/javafx/lib --add-modules javafx.controls,javafx.media -d bin src/programs/Task10.java
java --module-path /path/to/javafx/lib --add-modules javafx.controls,javafx.media -cp bin programs.Task10
```

## Output
Saved in [`output/gui_output.png`](output/gui_output.png):

![Experiment 14 Output](output/gui_output.png)

## Notes & Limitations
> **Note:** Compiles and launches cleanly with OpenJFX (`javafx.controls`, `javafx.media`). Because `FILE` in the original source points to a Windows path (`C:/Users/nikhi/Downloads/Girl You Loud (mp3cut.net).mp3`), launching on Linux displays `Error: Unable to load media file.` unless `FILE` is updated to an existing local `.mp3` path.
