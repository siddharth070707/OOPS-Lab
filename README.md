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

## Importing into Eclipse

Each experiment folder is a standalone Eclipse project:

1. Open **Eclipse IDE** (`File` → `Import...` → `General` → `Existing Projects into Workspace`).
2. Select the `OOPS-Lab` root directory (or an individual `ExpN_...` folder) and check the experiments to import.
3. For **Exp 14** and **Exp 15** (JavaFX), configure an Eclipse **User Library** named `JavaFX` pointing to your JavaFX SDK `lib/` folder (`Window` → `Preferences` → `Java` → `Build Path` → `User Libraries`), and add VM arguments when running:
   ```
   --module-path /path/to/javafx/lib --add-modules javafx.controls,javafx.media
   ```
4. For **Exp 11** (JDBC), add the `mysql-connector-j` JAR to the project's **Build Path** (`Properties` → `Java Build Path` → `Libraries` → `Classpath`).

## Compilation & Verification Summary

- **Experiments 1–10, 12, 13:** Compile and run with standard JDK (verified on OpenJDK 25); actual console outputs and Swing GUI screenshot captured in each `output/` directory.
- **Experiment 11 (JDBC):** Compiles cleanly with standard JDK. Full database execution requires MySQL Server and `mysql-connector-j` at runtime; running without the driver captures the handled `JDBC Driver not available.` output.
- **Experiment 14 (JavaFX Media Player):** Compiles and launches cleanly with OpenJFX (`javafx.controls`, `javafx.media`). The original source references a Windows MP3 path (`C:/Users/nikhi/Downloads/...`), so the captured GUI screenshot reflects its handled error message until a local media path is supplied.
- **Experiment 15 (JavaFX Real-Time Data Visualization):** Compiles and runs cleanly with OpenJFX (`javafx.controls`), with live CPU and JVM memory plotting captured in `output/gui_output.png`.
