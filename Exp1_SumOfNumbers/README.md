# Experiment 1: Sum of Numbers from 1 to N

## Aim
Write a Java program to compute the sum of integers from 1 to N with input validation for negative numbers.

## Program Description
Reads an integer `n` from standard input using `Scanner`. If `n >= 0`, computes the cumulative sum from `1` to `n` using a `for` loop; otherwise prints an error message.

## Source Code
- [`src/heyjava/expone.java`](src/heyjava/expone.java)

## Required Dependencies
- Standard JDK (`java.util.Scanner`)

## Compilation and Execution
```bash
javac -d bin src/heyjava/expone.java
java -cp bin heyjava.expone
```

## Output
Saved in [`output/output.txt`](output/output.txt):

```text
--- Valid Input ---
Input:
5

Output:
Enter the number: Sum from 1 is 5 is: 15
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================

========================================

--- Negative Input ---
Input:
-3

Output:
Enter the number: Input cannot be negative
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================
```
