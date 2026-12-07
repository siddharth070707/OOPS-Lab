# Experiment 3: Fibonacci Sequence using Recursion

## Aim
Write a recursive Java program to generate a Fibonacci sequence, find the Nth Fibonacci term, and count recursive function calls.

## Program Description
Defines a recursive `fibonacci(int n)` method with a static call counter. Provides a 3-option menu for series printing, term lookup, and call counting, rejecting non-positive inputs.

## Source Code
- [`src/three/fibo.java`](src/three/fibo.java)

## Required Dependencies
- Standard JDK (`java.util.Scanner`)

## Compilation and Execution
```bash
javac -d bin src/three/fibo.java
java -cp bin three.fibo
```

## Output
Saved in [`output/output.txt`](output/output.txt):

```text
--- Fibonacci Series ---
Input:
1
7

Output:
1. Fibonacci series
2. Fibonacci term
3. Number of calls
Enter your choice: Enter n: Fibonacci sequence: 0 1 1 2 3 5 8 
====================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
====================================

========================================

--- Fibonacci Term ---
Input:
2
6

Output:
1. Fibonacci series
2. Fibonacci term
3. Number of calls
Enter your choice: Enter n: Fibonacci value = 8

====================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
====================================

========================================

--- Function Calls ---
Input:
3
5

Output:
1. Fibonacci series
2. Fibonacci term
3. Number of calls
Enter your choice: Enter n: Function Calls = 15

====================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
====================================
```
