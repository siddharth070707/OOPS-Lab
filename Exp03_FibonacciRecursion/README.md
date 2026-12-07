# Exp 03 - Fibonacci sequence using recursion

## Program

```java
package three;

import java.util.Scanner;

public class fibo {
    static int count = 0;

     static int fibonacci(int n) {
         count++;
         if (n <= 1)
             return n;
         return fibonacci(n - 1) + fibonacci(n - 2);
     }

     public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

          System.out.println("1. Fibonacci series");
          System.out.println("2. Fibonacci term");
          System.out.println("3. Number of calls");

          System.out.print("Enter your choice: ");
          int ch = sc.nextInt();

          System.out.print("Enter n: ");
          int n = sc.nextInt();

          if (n <= 0) {
              System.out.println("Invalid input");
              sc.close();
              return;
          }

          if (ch == 1) {
              System.out.print("Fibonacci sequence: ");
              for (int i = 0; i < n; i++)
                  System.out.print(fibonacci(i) + " ");
          } else if (ch == 2) {
              System.out.println("Fibonacci value = " + fibonacci(n));
          } else if (ch == 3) {
              count = 0;
              fibonacci(n);
              System.out.println("Function Calls = " + count);
          } else {
              System.out.println("Invalid choice");
          }

          System.out.println();
          System.out.println("====================================");
          System.out.println("Name : Veerla Nikhil Siddharth");
          System.out.println("Reg no: 2117250020503");
          System.out.println("====================================");

          sc.close();
     }
}
```

## Output

### Output 1 (Fibonacci Series)

```text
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
```

### Output 2 (Fibonacci Term)

```text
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
```

### Output 3 (Function Calls Count)

```text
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

### Output 4 (Edge Case (n=1))

```text
Input:
1
1

Output:
1. Fibonacci series
2. Fibonacci term
3. Number of calls
Enter your choice: Enter n: Fibonacci sequence: 0 
====================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
====================================
```

### Output 5 (Invalid Input (n=0))

```text
Input:
1
0

Output:
1. Fibonacci series
2. Fibonacci term
3. Number of calls
Enter your choice: Enter n: Invalid input
```

### Output 6 (Invalid Choice)

```text
Input:
5
4

Output:
1. Fibonacci series
2. Fibonacci term
3. Number of calls
Enter your choice: Enter n: Invalid choice

====================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
====================================
```

## How to Run

```bash
javac -d bin src/three/fibo.java
java -cp bin three.fibo
```
