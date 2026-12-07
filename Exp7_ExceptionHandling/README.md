# Experiment 7: Exception Handling (Division by Zero)

## Aim
Write a Java program demonstrating exception handling with `try-catch-finally` for division and input validation.

## Program Description
Reads two integers and checks for zero divisor as well as catching `ArithmeticException` and `InputMismatchException`, always executing the `finally` completion block.

## Source Code
- [`src/record/exp7.java`](src/record/exp7.java)

## Required Dependencies
- Standard JDK (`java.util.InputMismatchException`, `java.util.Scanner`)

## Compilation and Execution
```bash
javac -d bin src/record/exp7.java
java -cp bin record.exp7
```

## Output
Saved in [`output/output.txt`](output/output.txt):

```text
--- Valid Division ---
Input:
20 4

Output:
Veerla Nikhil Siddharth
2117250020503
Enter two numbers: Quotient = 5
Program execution completed

========================================

--- Divide by Zero ---
Input:
10 0

Output:
Veerla Nikhil Siddharth
2117250020503
Enter two numbers: Cannot divide by zero
Program execution completed
```
