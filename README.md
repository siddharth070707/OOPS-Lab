# OOP Lab (CS23322)

**Name:** Veerla Nikhil Siddharth  
**Register Number:** 2117250020503

Each `Exp01`–`Exp15` folder is an independent Eclipse project containing its Java source code in `src/`, execution outputs in `output/`, and complete program and output records in `README.md`.

## Experiments

| No. | Experiment | Folder |
|----:|------------|--------|
| 01 | Sum of numbers from 1 to N | [Exp01_SumOfNumbers](Exp01_SumOfNumbers) |
| 02 | Prime number check and range | [Exp02_PrimeCheck](Exp02_PrimeCheck) |
| 03 | Fibonacci sequence using recursion | [Exp03_FibonacciRecursion](Exp03_FibonacciRecursion) |
| 04 | Classes and objects (Car) | [Exp04_ClassesAndObjects](Exp04_ClassesAndObjects) |
| 05 | Inheritance (Shape, Circle, Rectangle) | [Exp05_Inheritance](Exp05_Inheritance) |
| 06 | Banking system using interfaces | [Exp06_InterfaceBanking](Exp06_InterfaceBanking) |
| 07 | Exception handling (divide by zero) | [Exp07_ExceptionHandling](Exp07_ExceptionHandling) |
| 08 | Multithreaded race | [Exp08_MultithreadedRace](Exp08_MultithreadedRace) |
| 09 | Generic binary tree (Node<T>) with DFS and BFS | [Exp09_GenericBinaryTree](Exp09_GenericBinaryTree) |
| 10 | Client-server connection using sockets | [Exp10_SocketProgramming](Exp10_SocketProgramming) |
| 11 | MySQL database connectivity using JDBC | [Exp11_JDBC](Exp11_JDBC) |
| 12 | Multithreaded server using Java RMI | [Exp12_RMI](Exp12_RMI) |
| 13 | Temperature converter GUI (Swing) | [Exp13_TemperatureConverter](Exp13_TemperatureConverter) |
| 14 | Media player (JavaFX) | [Exp14_MediaPlayer](Exp14_MediaPlayer) |
| 15 | Real-time data visualization (JavaFX) | [Exp15_RealTimeDataVisualization](Exp15_RealTimeDataVisualization) |

## Eclipse and Maven Setup

1. **Experiments 01–10, 12, 13 (Standard JDK):**  
   Import via **File -> Import -> General -> Existing Projects into Workspace**.
2. **Experiments 11, 14, 15 (Eclipse Maven / m2e):**  
   Configured with both `.project`/`.classpath` (`m2e` container) and `pom.xml`. Import via **File -> Import -> Maven -> Existing Maven Projects** (or **Existing Projects into Workspace** with Eclipse m2e enabled), or run from the terminal:
   - **Exp 11 (JDBC):** Initialize MySQL with [`Exp11_JDBC/setup.sql`](Exp11_JDBC/setup.sql), configure local gitignored `Exp11_JDBC/.env` (`DB_URL`, `DB_USER`, `DB_PASSWORD`), then run `set -a && . ./.env && set +a && mvn compile exec:java`.
   - **Exp 14 (Media Player):** Run `mvn compile javafx:run` inside [`Exp14_MediaPlayer`](Exp14_MediaPlayer) (loads [`media/sample_tone.wav`](Exp14_MediaPlayer/media/sample_tone.wav) or a file selected via **Open File**).
   - **Exp 15 (Real-Time Data Visualization):** Run `mvn compile javafx:run` inside [`Exp15_RealTimeDataVisualization`](Exp15_RealTimeDataVisualization).

## Running with Docker

Docker builds an Ubuntu 24.04 environment with OpenJDK 21, OpenJFX, MySQL Connector/J, and a MySQL 8.4 service initialized from [`Exp11_JDBC/setup.sql`](Exp11_JDBC/setup.sql).

### 1. Configure Environment Variables

Copy [`.env.example`](.env.example) to `.env` in the repository root and set your passwords (`.env` is gitignored and never committed):

```bash
cp .env.example .env
```

### 2. Build the Image

```bash
docker compose build
```

### 3. Run Any Experiment

Pass an experiment number (`1`–`15`), or run without arguments for the interactive menu:

```bash
docker compose run --rm lab 1
docker compose run --rm lab
```

- **Experiments 01–09:** Run interactively in the terminal.
- **Experiment 10 (Sockets):** Starts the TCP server in the background and runs the client against `localhost:5050`.
- **Experiment 11 (JDBC):** Connects automatically to the `db` MySQL container using `DB_URL`, `DB_USER`, and `DB_PASSWORD` from `.env`.
- **Experiment 12 (RMI):** Starts the RMI registry/server in the background and runs the multithreaded RMI client.
- **Experiments 13–15 (Swing & JavaFX GUI on Ubuntu):** Forward the host X11 display (`DISPLAY`, `/tmp/.X11-unix`, and `$XAUTHORITY` using `HOST_UID`/`HOST_GID`, defaulting to `1000:1000`). On Ubuntu (X11 or Wayland/Xwayland), ensure `DISPLAY` and `XAUTHORITY` are exported in your desktop shell, or if running on X11 without `XAUTHORITY`, grant local access with `xhost +local:docker` before running `13`, `14`, or `15` (and revoke with `xhost -local:docker` afterward):

```bash
docker compose run --rm lab 13
docker compose run --rm lab 14
docker compose run --rm lab 15
```

Audio playback inside the container requires host audio/PulseAudio device forwarding (not configured by default), while the JavaFX MediaPlayer UI, slider, and controls run normally over X11.

### 4. Stop Containers

```bash
docker compose down
```
