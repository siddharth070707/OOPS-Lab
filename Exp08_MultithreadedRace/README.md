# Exp 08 - Multithreaded race

## Program

```java
package record;

import java.util.Scanner;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

class Runner extends Thread {
    private static final Object LOCK = new Object();
    private final String name;
    private final int delay;
    private final AtomicBoolean winnerFlag;
    private final CountDownLatch startSignal;

     Runner(String name, int delay, AtomicBoolean winnerFlag,
            CountDownLatch startSignal) {
         this.name = name;
         this.delay = delay;
         this.winnerFlag = winnerFlag;
         this.startSignal = startSignal;
     }

     @Override
     public void run() {
         try {
             if (startSignal != null) {
                 startSignal.await();
             }

                for (int i = 1; i <= 10; i++) {
                    System.out.println(name + " : " + i);
                    if (i < 10) {
                        Thread.sleep(delay);
                    }
                }

              synchronized (LOCK) {
                  System.out.println(name + " Finished!");
                  if (winnerFlag.compareAndSet(false, true)) {
                      System.out.println(name + " Wins the Race!");
                  }
              }
          } catch (InterruptedException e) {
              System.out.println(name + " was interrupted.");
          }
     }
}

public class VeerlaNikhilSiddharth {
    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);

          System.out.print("Enter which runner starts first (A / B / Both): ");
          String first = sc.next().trim().toUpperCase();

          System.out.print("Enter Thread.sleep delay of Runner A (ms): ");
          int delayA = sc.nextInt();

          System.out.print("Enter Thread.sleep delay of Runner B (ms): ");
          int delayB = sc.nextInt();

          AtomicBoolean winnerFlag = new AtomicBoolean(false);

          if (first.equals("A")) {
              Runner a = new Runner("Runner A", delayA, winnerFlag, null);
              Runner b = new Runner("Runner B", delayB, winnerFlag, null);

                a.start();

                Thread.sleep(50);
                b.start();

                a.join();
                b.join();

          } else if (first.equals("B")) {
              Runner a = new Runner("Runner A", delayA, winnerFlag, null);
              Runner b = new Runner("Runner B", delayB, winnerFlag, null);

                b.start();
                Thread.sleep(50);
                a.start();

                a.join();
                b.join();

          } else {
              CountDownLatch latch = new CountDownLatch(1);

                Runner a = new Runner("Runner A", delayA, winnerFlag, latch);
                Runner b = new Runner("Runner B", delayB, winnerFlag, latch);

                a.start();
                b.start();
                latch.countDown();

                a.join();
                b.join();
          }

          System.out.println("--- Race Ended ---");
          System.out.println("\nName : Veerla Nikhil Siddharth");
          System.out.println("Reg No : 2117250020503");

          sc.close();
     }
}
```

## Output

### Output 1 (Both Start Simultaneously)

```text
Input:
Both
30
50

Output:
Enter which runner starts first (A / B / Both): Enter Thread.sleep delay of Runner A (ms): Enter Thread.sleep delay of Runner B (ms): Runner A : 1
Runner B : 1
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

### Output 2 (Runner A Starts First)

```text
Input:
A
30
30

Output:
Enter which runner starts first (A / B / Both): Enter Thread.sleep delay of Runner A (ms): Enter Thread.sleep delay of Runner B (ms): Runner A : 1
Runner A : 2
Runner B : 1
Runner A : 3
Runner B : 2
Runner A : 4
Runner B : 3
Runner A : 5
Runner B : 4
Runner A : 6
Runner B : 5
Runner A : 7
Runner B : 6
Runner A : 8
Runner B : 7
Runner A : 9
Runner B : 8
Runner A : 10
Runner A Finished!
Runner A Wins the Race!
Runner B : 9
Runner B : 10
Runner B Finished!
--- Race Ended ---

Name : Veerla Nikhil Siddharth
Reg No : 2117250020503
```

### Output 3 (Runner B Starts First)

```text
Input:
B
30
30

Output:
Enter which runner starts first (A / B / Both): Enter Thread.sleep delay of Runner A (ms): Enter Thread.sleep delay of Runner B (ms): Runner B : 1
Runner B : 2
Runner A : 1
Runner B : 3
Runner A : 2
Runner B : 4
Runner A : 3
Runner B : 5
Runner A : 4
Runner B : 6
Runner A : 5
Runner B : 7
Runner A : 6
Runner B : 8
Runner A : 7
Runner B : 9
Runner A : 8
Runner B : 10
Runner B Finished!
Runner B Wins the Race!
Runner A : 9
Runner A : 10
Runner A Finished!
--- Race Ended ---

Name : Veerla Nikhil Siddharth
Reg No : 2117250020503
```

## How to Run

```bash
javac -d bin src/record/VeerlaNikhilSiddharth.java
java -cp bin record.VeerlaNikhilSiddharth
```
