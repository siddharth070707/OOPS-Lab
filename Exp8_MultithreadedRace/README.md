# Experiment 8: Multithreaded Race Simulation

## Aim
Write a multithreaded Java program simulating a concurrent race between two runner threads.

## Program Description
Extends `Thread` with `Runner`, coordinating synchronized start (`CountDownLatch`), thread sleep delays, and thread-safe winner determination (`AtomicBoolean` + synchronized lock).

## Source Code
- [`src/record/VeerlaNikhilSiddharth.java`](src/record/VeerlaNikhilSiddharth.java)

## Required Dependencies
- Standard JDK (`java.util.concurrent.*`)

## Compilation and Execution
```bash
javac -d bin src/record/VeerlaNikhilSiddharth.java
java -cp bin record.VeerlaNikhilSiddharth
```

## Output
Saved in [`output/output.txt`](output/output.txt):

```text
Input:
Both
30
50

Output:
Enter which runner starts first (A / B / Both): Enter Thread.sleep delay of Runner A (ms): Enter Thread.sleep delay of Runner B (ms): Runner B : 1
Runner A : 1
Runner A : 2
Runner B : 2
Runner A : 3
Runner A : 4
Runner B : 3
Runner A : 5
Runner B : 4
Runner A : 6
Runner A : 7
Runner B : 5
Runner A : 8
Runner A : 9
Runner B : 6
Runner A : 10
Runner A Finished!
Runner A Wins the Race!
Runner B : 7
Runner B : 8
Runner B : 9
Runner B : 10
Runner B Finished!
--- Race Ended ---

Name : Veerla Nikhil Siddharth
Reg No : 2117250020503
```
