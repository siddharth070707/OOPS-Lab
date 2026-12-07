# OOPS Lab (Java)

**Name:** Veerla Nikhil Siddharth  
**Register Number:** 2117250020503

An Eclipse-ready collection of 15 Object-Oriented Programming (Java) lab experiments. Each `ExpN_...` directory is an independent Eclipse Java project containing `.project`, `.classpath`, `.settings/`, source files under `src/`, actual execution outputs under `output/`, and detailed experiment documentation in `README.md`.

## Experiments

| No. | Experiment | Source File(s) | Output |
|----:|------------|----------------|--------|
| 1 | [Sum of Numbers from 1 to N](Exp1_SumOfNumbers) | [`expone.java`](Exp1_SumOfNumbers/src/heyjava/expone.java) | [`output.txt`](Exp1_SumOfNumbers/output/output.txt) |
| 2 | [Prime Number Check and Range Listing](Exp2_PrimeCheck) | [`exp_two.java`](Exp2_PrimeCheck/src/heyjava/exp_two.java) | [`output.txt`](Exp2_PrimeCheck/output/output.txt) |
| 3 | [Fibonacci Sequence using Recursion](Exp3_FibonacciRecursion) | [`fibo.java`](Exp3_FibonacciRecursion/src/three/fibo.java) | [`output.txt`](Exp3_FibonacciRecursion/output/output.txt) |
| 4 | [Classes and Objects (Car)](Exp4_ClassesAndObjects) | [`Car1.java`](Exp4_ClassesAndObjects/src/clg/Car1.java) | [`output.txt`](Exp4_ClassesAndObjects/output/output.txt) |
| 5 | [Area Calculation (Circle and Rectangle)](Exp5_AreaCalculation) | [`main1.java`](Exp5_AreaCalculation/src/clg/main1.java) | [`output.txt`](Exp5_AreaCalculation/output/output.txt) |
| 6 | [Banking System using Interfaces](Exp6_InterfaceBanking) | [`main_6.java`](Exp6_InterfaceBanking/src/main_progs/main_6.java) | [`output.txt`](Exp6_InterfaceBanking/output/output.txt) |
| 7 | [Exception Handling (Division by Zero)](Exp7_ExceptionHandling) | [`exp7.java`](Exp7_ExceptionHandling/src/record/exp7.java) | [`output.txt`](Exp7_ExceptionHandling/output/output.txt) |
| 8 | [Multithreaded Race Simulation](Exp8_MultithreadedRace) | [`VeerlaNikhilSiddharth.java`](Exp8_MultithreadedRace/src/record/VeerlaNikhilSiddharth.java) | [`output.txt`](Exp8_MultithreadedRace/output/output.txt) |
| 9 | [Binary Tree Traversals (DFS and BFS)](Exp9_BinaryTreeTraversal) | [`VeerlaNikhilSiddharth.java`](Exp9_BinaryTreeTraversal/src/record/VeerlaNikhilSiddharth.java) | [`output.txt`](Exp9_BinaryTreeTraversal/output/output.txt) |
| 10 | [Client-Server Socket Programming](Exp10_SocketProgramming) | [`Server.java`](Exp10_SocketProgramming/src/task/Server.java), [`Client.java`](Exp10_SocketProgramming/src/task/Client.java) | [`server_output.txt`](Exp10_SocketProgramming/output/server_output.txt), [`client_output.txt`](Exp10_SocketProgramming/output/client_output.txt) |
| 11 | [MySQL Database Connectivity using JDBC](Exp11_JDBC) | [`mainprg11.java`](Exp11_JDBC/src/databaseconnection/mainprg11.java) | [`output.txt`](Exp11_JDBC/output/output.txt) |
| 12 | [Multithreaded Server using Java RMI](Exp12_RMI) | [`TaskService.java`](Exp12_RMI/src/TaskService.java), [`TaskServiceImpl.java`](Exp12_RMI/src/TaskServiceImpl.java), [`Server.java`](Exp12_RMI/src/Server.java), [`Client.java`](Exp12_RMI/src/Client.java) | [`server_output.txt`](Exp12_RMI/output/server_output.txt), [`client_output.txt`](Exp12_RMI/output/client_output.txt) |
| 13 | [Temperature Converter GUI (Swing)](Exp13_TemperatureConverter) | [`Task1.java`](Exp13_TemperatureConverter/src/Task1.java) | [`gui_output.png`](Exp13_TemperatureConverter/output/gui_output.png) |
| 14 | [Media Player (JavaFX)](Exp14_MediaPlayer) | [`Task10.java`](Exp14_MediaPlayer/src/programs/Task10.java) | [`gui_output.png`](Exp14_MediaPlayer/output/gui_output.png) |
| 15 | [Real-Time Data Visualization (JavaFX)](Exp15_RealTimeDataVisualization) | [`Task1.java`](Exp15_RealTimeDataVisualization/src/Task1.java) | [`gui_output.png`](Exp15_RealTimeDataVisualization/output/gui_output.png) |

## Importing into Eclipse & Running with Maven

Each experiment folder is a standalone Eclipse project, and **Exp 11**, **Exp 14**, and **Exp 15** also include Maven `pom.xml` configurations:

1. **Eclipse Java Project Import:** Open **Eclipse IDE** (`File` → `Import...` → `General` → `Existing Projects into Workspace`), select `OOPS-Lab` (or an individual `ExpN_...` folder), and import the projects.
2. **Maven Import / CLI (Exp 11, Exp 14, Exp 15):** You can also import `Exp11_JDBC`, `Exp14_MediaPlayer`, and `Exp15_RealTimeDataVisualization` via `File` → `Import...` → `Maven` → `Existing Maven Projects`, or run them from the terminal:
   - **Exp 11 (JDBC):** Initialize MySQL with `mysql -u root -p < Exp11_JDBC/setup.sql`, set `DB_URL`, `DB_USER`, and `DB_PASSWORD`, then run `mvn compile exec:java` inside `Exp11_JDBC`.
   - **Exp 14 (Media Player):** Run `mvn compile javafx:run` inside `Exp14_MediaPlayer` (plays bundled `media/sample_tone.wav` or any file chosen via **Open File**).
   - **Exp 15 (Data Visualization):** Run `mvn compile javafx:run` inside `Exp15_RealTimeDataVisualization`.
3. **Plain Eclipse Java Build Path (without m2e):** For **Exp 14** and **Exp 15**, configure a `JavaFX` User Library pointing to your JavaFX SDK `lib/` folder and pass `--module-path /path/to/javafx/lib --add-modules javafx.controls,javafx.media` in VM arguments. For **Exp 11**, add `mysql-connector-j` to the project Build Path.

## Compilation & Verification Summary

- **Experiments 1–10, 12, 13:** Compile and run with standard JDK (verified on OpenJDK 25); actual console outputs and Swing GUI screenshot captured in each `output/` directory.
- **Experiment 11 (JDBC):** Compiles and resolves `com.mysql:mysql-connector-j:9.1.0` via Maven (`mvn compile exec:java`), loads `com.mysql.cj.jdbc.Driver`, and reads credentials from `DB_URL`, `DB_USER`, and `DB_PASSWORD` environment variables. Because no MySQL Server daemon is installed/running on the verification host (`localhost:3306`), live SQL row retrieval from `setup.sql` could not execute here and resulted in the captured `Communications link failure` output.
- **Experiment 14 (JavaFX Media Player):** Compiles and launches cleanly via Maven (`mvn compile javafx:run`) using OpenJFX 21.0.5, plays the bundled `media/sample_tone.wav` audio file, supports selecting arbitrary local audio files via `FileChooser`, and has live playback verified in `output/gui_output.png`.
- **Experiment 15 (JavaFX Real-Time Data Visualization):** Compiles with zero warnings and runs cleanly via Maven (`mvn compile javafx:run`) using OpenJFX 21.0.5, with live CPU and JVM memory plotting verified in `output/gui_output.png`.
