# Experiment 14: Media Player (JavaFX)

## Aim
Write a JavaFX desktop media player with playback controls, file chooser support, and a seek slider.

## Program Description
Extends `javafx.application.Application` to load audio/media files via `Media` and `MediaPlayer`. Automatically loads the bundled relative sample audio [`media/sample_tone.wav`](media/sample_tone.wav) on startup and includes an **Open File** (`FileChooser`) button to select any local `.wav`, `.mp3`, `.aac`, `.m4a`, or `.mp4` file, along with **Play**, **Pause**, **Stop** buttons and a live seek `Slider`.

## Source Code & Assets
- [`src/programs/Task10.java`](src/programs/Task10.java)
- [`pom.xml`](pom.xml) (configures `javafx-controls`, `javafx-media`, and `javafx-maven-plugin`)
- [`media/sample_tone.wav`](media/sample_tone.wav) (bundled 3-second synthesized sample audio)

## Required Dependencies
- JDK 21+
- Apache Maven 3.9+ (automatically downloads OpenJFX `javafx-controls` and `javafx-media`)
- Graphical display environment

## Compilation and Execution

### Using Maven (Recommended)
Run from the `Exp14_MediaPlayer` directory so the relative path `media/sample_tone.wav` resolves automatically:
```bash
mvn compile javafx:run
```

### Using Eclipse IDE
- **Maven import:** `File` → `Import...` → `Maven` → `Existing Maven Projects` → select `Exp14_MediaPlayer`, then run goal `javafx:run`.
- **Plain Java import:** `File` → `Import...` → `General` → `Existing Projects into Workspace`, configure the `JavaFX` User Library, and pass `--module-path /path/to/javafx/lib --add-modules javafx.controls,javafx.media` in Run Configuration VM arguments.

## Output
Saved in [`output/gui_output.png`](output/gui_output.png) (captured during active playback of `media/sample_tone.wav`):

![Experiment 14 Output](output/gui_output.png)
