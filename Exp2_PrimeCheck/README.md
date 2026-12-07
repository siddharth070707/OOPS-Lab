# Experiment 2: Prime Number Check and Range Listing

## Aim
Write a menu-driven Java program to check whether a given number is prime and to list all prime numbers in a specified range.

## Program Description
Uses a `switch` menu with input validation (`Scanner.hasNextInt()`). Option 1 checks primality of a single integer; Option 2 iterates from `start` to `end` and prints all prime numbers.

## Source Code
- [`src/heyjava/exp_two.java`](src/heyjava/exp_two.java)

## Required Dependencies
- Standard JDK (`java.util.Scanner`)

## Compilation and Execution
```bash
javac -d bin src/heyjava/exp_two.java
java -cp bin heyjava.exp_two
```

## Output
Saved in [`output/output.txt`](output/output.txt):

```text
--- Check Prime ---
Input:
1
7

Output:
1. Check Prime
2. Range of Prime Numbers
Enter your choice: Enter a number: 7 is Prime
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================

========================================

--- Range of Primes ---
Input:
2
10 30

Output:
1. Check Prime
2. Range of Prime Numbers
Enter your choice: Enter start and end: Prime numbers:
11 
13 
17 
19 
23 
29 
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================
```
