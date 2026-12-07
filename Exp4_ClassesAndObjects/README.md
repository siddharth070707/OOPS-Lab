# Experiment 4: Classes and Objects (Car)

## Aim
Write a Java program demonstrating classes, constructors, object arrays, and state-mutating methods.

## Program Description
Defines a `Car` class (`model`, `color`, `running`) with `start()` and `stop()` methods, and a `Car1` driver class managing an array of `Car` instances via an interactive loop (`start`, `stop`, `change`, `exit`).

## Source Code
- [`src/clg/Car1.java`](src/clg/Car1.java)

## Required Dependencies
- Standard JDK (`java.util.Scanner`)

## Compilation and Execution
```bash
javac -d bin src/clg/Car1.java
java -cp bin clg.Car1
```

## Output
Saved in [`output/output.txt`](output/output.txt):

```text
Input:
2
Honda Civic
Red
Toyota Camry
Blue
start
change
Black
start
stop
exit

Output:
Enter number of cars: Enter car model: Enter car color: Enter car model: Enter car color: 
Enter 'start', 'stop', 'change' or 'exit': Honda Civic (Red) has started.
Toyota Camry (Blue) has started.

Enter 'start', 'stop', 'change' or 'exit': Enter new color: 
Enter 'start', 'stop', 'change' or 'exit': Honda Civic (Black) has started.
Toyota Camry (Black) has started.

Enter 'start', 'stop', 'change' or 'exit': Honda Civic (Black) has stopped.
Toyota Camry (Black) has stopped.

Enter 'start', 'stop', 'change' or 'exit': 
================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
===============================
```
