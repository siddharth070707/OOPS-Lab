# OOPS Lab (Java)

**Name:** Veerla Nikhil Siddharth  
**Register Number:** 2117250020503

Each `Exp01`–`Exp15` folder is an independent Eclipse Java project with its source code in `src/`, execution output in `output/`, and full program + output documentation in `README.md`.

## Experiments

| No. | Experiment | Description | Folder |
|----:|------------|-------------|--------|
| 01 | [Sum of Numbers from 1 to N](Exp01_SumOfNumbers) | Calculates the sum of integers from 1 to N with negative-input validation. | [`Exp01_SumOfNumbers`](Exp01_SumOfNumbers) |
| 02 | [Prime Number Check and Range Listing](Exp02_PrimeCheck) | Menu-driven program to check primality of a number or list primes in a range. | [`Exp02_PrimeCheck`](Exp02_PrimeCheck) |
| 03 | [Fibonacci Sequence using Recursion](Exp03_FibonacciRecursion) | Recursive Fibonacci menu supporting sequence printing, Nth term lookup, and call counting. | [`Exp03_FibonacciRecursion`](Exp03_FibonacciRecursion) |
| 04 | [Classes and Objects (Car)](Exp04_ClassesAndObjects) | Models a `Car` class and manages an array of `Car` objects interactively. | [`Exp04_ClassesAndObjects`](Exp04_ClassesAndObjects) |
| 05 | [Area Calculation (Circle and Rectangle)](Exp05_AreaCalculation) | Computes the area of a circle and a rectangle rounded to two decimal places. | [`Exp05_AreaCalculation`](Exp05_AreaCalculation) |
| 06 | [Banking System using Interfaces](Exp06_InterfaceBanking) | Menu-driven banking operations (`deposit`, `withdraw`, `checkBalance`) via a `Bank` interface. | [`Exp06_InterfaceBanking`](Exp06_InterfaceBanking) |
| 07 | [Exception Handling (Division by Zero)](Exp07_ExceptionHandling) | Handles `ArithmeticException`, `InputMismatchException`, and `finally` blocks. | [`Exp07_ExceptionHandling`](Exp07_ExceptionHandling) |
| 08 | [Multithreaded Race Simulation](Exp08_MultithreadedRace) | Simulates a race between two `Thread` runners using `CountDownLatch` and `AtomicBoolean`. | [`Exp08_MultithreadedRace`](Exp08_MultithreadedRace) |
| 09 | [Binary Tree Traversals (DFS and BFS)](Exp09_BinaryTreeTraversal) | Parses binary tree inputs and computes Preorder, Inorder, Postorder (DFS) and Level Order (BFS). | [`Exp09_BinaryTreeTraversal`](Exp09_BinaryTreeTraversal) |
| 10 | [Client-Server Socket Programming](Exp10_SocketProgramming) | TCP socket client-server communication on port `5050`. | [`Exp10_SocketProgramming`](Exp10_SocketProgramming) |
| 11 | [MySQL Database Connectivity using JDBC](Exp11_JDBC) | Connects to MySQL via Maven `mysql-connector-j` and `.env` credentials to query `students`. | [`Exp11_JDBC`](Exp11_JDBC) |
| 12 | [Multithreaded Server using Java RMI](Exp12_RMI) | Distributed RMI `TaskService` handling concurrent multithreaded client requests. | [`Exp12_RMI`](Exp12_RMI) |
| 13 | [Temperature Converter GUI (Swing)](Exp13_TemperatureConverter) | Swing desktop GUI converting Celsius and Fahrenheit with input validation. | [`Exp13_TemperatureConverter`](Exp13_TemperatureConverter) |
| 14 | [Media Player (JavaFX)](Exp14_MediaPlayer) | JavaFX media player with `FileChooser`, Play/Pause/Stop controls, and seek slider. | [`Exp14_MediaPlayer`](Exp14_MediaPlayer) |
| 15 | [Real-Time Data Visualization (JavaFX)](Exp15_RealTimeDataVisualization) | JavaFX `LineChart` plotting live CPU and JVM memory usage every second. | [`Exp15_RealTimeDataVisualization`](Exp15_RealTimeDataVisualization) |

## Importing into Eclipse & Running

1. **Eclipse Java Projects (All Experiments):**  
   `File` → `Import...` → `General` → `Existing Projects into Workspace`, then select `OOPS-Lab` or any individual `ExpNN_...` folder.
2. **Maven Projects (`Exp11_JDBC`, `Exp14_MediaPlayer`, `Exp15_RealTimeDataVisualization`):**  
   Import via `File` → `Import...` → `Maven` → `Existing Maven Projects`, or run from the experiment folder:
   - **Exp 11 (JDBC):** Initialize MySQL with [`Exp11_JDBC/setup.sql`](Exp11_JDBC/setup.sql), configure local gitignored `Exp11_JDBC/.env` (`DB_URL`, `DB_USER`, `DB_PASSWORD`), then run `set -a && . ./.env && set +a && mvn compile exec:java`.
   - **Exp 14 (Media Player):** Run `mvn compile javafx:run` inside [`Exp14_MediaPlayer`](Exp14_MediaPlayer) (plays bundled [`media/sample_tone.wav`](Exp14_MediaPlayer/media/sample_tone.wav) or any file picked via **Open File**).
   - **Exp 15 (Real-Time Data Visualization):** Run `mvn compile javafx:run` inside [`Exp15_RealTimeDataVisualization`](Exp15_RealTimeDataVisualization).
