# OOPS Lab (Java)

**Name:** Veerla Nikhil Siddharth  
**Register Number:** 2117250020503

An organized collection of 15 Object-Oriented Programming (Java) lab experiments. Each experiment is placed in its own `ExpN_...` directory containing the Java source file(s) under `src/` and an experiment `README.md`.

## Experiments

| No. | Experiment | Description |
|----:|------------|-------------|
| 1 | [Sum of Numbers from 1 to N](Exp1_SumOfNumbers) | Calculates the sum of integers from 1 to N with input validation for negative numbers. |
| 2 | [Prime Number Check & Range](Exp2_PrimeCheck) | Menu-driven program to check whether a number is prime or list all prime numbers within a given range. |
| 3 | [Fibonacci Sequence using Recursion](Exp3_FibonacciRecursion) | Menu-driven recursive Fibonacci program supporting sequence generation, Nth term lookup, and recursive call counting. |
| 4 | [Classes and Objects (Car)](Exp4_ClassesAndObjects) | Models a Car class with attributes and methods to start, stop, and update color across an array of Car objects. |
| 5 | [Area Calculation (Circle and Rectangle)](Exp5_AreaCalculation) | Calculates the area of a circle and a rectangle from user input, rounded to two decimal places. |
| 6 | [Banking System using Interfaces](Exp6_InterfaceBanking) | Implements a Bank interface with an Account class supporting deposit, withdrawal, and balance checking. |
| 7 | [Exception Handling (Division by Zero)](Exp7_ExceptionHandling) | Demonstrates try-catch-finally exception handling for division by zero and invalid numeric input. |
| 8 | [Multithreaded Race Simulation](Exp8_MultithreadedRace) | Simulates a race between two Runner threads using Thread, CountDownLatch, and AtomicBoolean synchronization. |
| 9 | [Binary Tree Traversals (DFS & BFS)](Exp9_BinaryTreeTraversal) | Parses tree representations and computes DFS (Preorder, Inorder, Postorder) and BFS (Level Order) traversals. |
| 10 | [Client-Server Socket Programming](Exp10_SocketProgramming) | Implements TCP socket communication between Server and Client on port 5050. |
| 11 | [MySQL Database Connectivity using JDBC](Exp11_JDBC) | Connects to a MySQL database via JDBC (`com.mysql.cj.jdbc.Driver`) and queries the `students` table with SQL error handling. |
| 12 | [Multithreaded Server using Java RMI](Exp12_RMI) | Demonstrates remote method invocation with `TaskService`, `TaskServiceImpl`, `Server`, and a multi-threaded `Client`. |
| 13 | [Temperature Converter GUI (Swing)](Exp13_TemperatureConverter) | Java Swing desktop application converting temperatures between Celsius and Fahrenheit with input validation. |
| 14 | [Media Player (JavaFX)](Exp14_MediaPlayer) | JavaFX audio/media player featuring Play, Pause, Stop buttons and a seek slider. |
| 15 | [Real-Time Data Visualization (JavaFX)](Exp15_RealTimeDataVisualization) | JavaFX LineChart displaying live CPU and JVM memory usage updated every second via `OperatingSystemMXBean` and `Timeline`. |

## Compilation & Dependencies

- **Experiments 1–10, 12, 13:** Standard JDK (`javac` / `java`). Verified compiling on OpenJDK 25.
- **Experiment 11 (JDBC):** Compiles with standard JDK (`java.sql.*`); requires **MySQL Connector/J** (`mysql-connector-j`) and a MySQL server with a `students` table at runtime.
- **Experiment 14 (Media Player):** Requires **JavaFX SDK** (`javafx.controls`, `javafx.media`) to compile and run, plus an accessible media file at the path configured in `Task10.java`.
- **Experiment 15 (Real-Time Data Visualization):** Requires **JavaFX SDK** (`javafx.controls`) to compile and run.
