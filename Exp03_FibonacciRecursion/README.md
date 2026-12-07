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

### Test Case 1: Fibonacci series (n=7)

- **Input:** `1 | 7`
- **Expected Output:** Fibonacci sequence: 0 1 1 2 3 5 8
- **Status:** PASS

**Actual Output:**
```text
1. Fibonacci series
2. Fibonacci term
3. Number of calls
Enter your choice: Enter n: Fibonacci sequence: 0 1 1 2 3 5 8 
====================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
====================================
```

### Test Case 2: Series boundary (n=1)

- **Input:** `1 | 1`
- **Expected Output:** Fibonacci sequence: 0
- **Status:** PASS

**Actual Output:**
```text
1. Fibonacci series
2. Fibonacci term
3. Number of calls
Enter your choice: Enter n: Fibonacci sequence: 0 
====================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
====================================
```

### Test Case 3: Series boundary (n=2)

- **Input:** `1 | 2`
- **Expected Output:** Fibonacci sequence: 0 1
- **Status:** PASS

**Actual Output:**
```text
1. Fibonacci series
2. Fibonacci term
3. Number of calls
Enter your choice: Enter n: Fibonacci sequence: 0 1 
====================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
====================================
```

### Test Case 4: Fibonacci term (n=6)

- **Input:** `2 | 6`
- **Expected Output:** Fibonacci value = 8
- **Status:** PASS

**Actual Output:**
```text
1. Fibonacci series
2. Fibonacci term
3. Number of calls
Enter your choice: Enter n: Fibonacci value = 8

====================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
====================================
```

### Test Case 5: Term boundary (n=1)

- **Input:** `2 | 1`
- **Expected Output:** Fibonacci value = 1
- **Status:** PASS

**Actual Output:**
```text
1. Fibonacci series
2. Fibonacci term
3. Number of calls
Enter your choice: Enter n: Fibonacci value = 1

====================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
====================================
```

### Test Case 6: Term larger input (n=10)

- **Input:** `2 | 10`
- **Expected Output:** Fibonacci value = 55
- **Status:** PASS

**Actual Output:**
```text
1. Fibonacci series
2. Fibonacci term
3. Number of calls
Enter your choice: Enter n: Fibonacci value = 55

====================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
====================================
```

### Test Case 7: Recursive call count (n=5)

- **Input:** `3 | 5`
- **Expected Output:** Function Calls = 15
- **Status:** PASS

**Actual Output:**
```text
1. Fibonacci series
2. Fibonacci term
3. Number of calls
Enter your choice: Enter n: Function Calls = 15

====================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
====================================
```

### Test Case 8: Recursive call count boundary (n=1)

- **Input:** `3 | 1`
- **Expected Output:** Function Calls = 1
- **Status:** PASS

**Actual Output:**
```text
1. Fibonacci series
2. Fibonacci term
3. Number of calls
Enter your choice: Enter n: Function Calls = 1

====================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
====================================
```

### Test Case 9: Invalid zero input (n=0)

- **Input:** `1 | 0`
- **Expected Output:** Invalid input
- **Status:** PASS

**Actual Output:**
```text
1. Fibonacci series
2. Fibonacci term
3. Number of calls
Enter your choice: Enter n: Invalid input
```

### Test Case 10: Invalid menu choice (5)

- **Input:** `5 | 4`
- **Expected Output:** Invalid choice
- **Status:** PASS

**Actual Output:**
```text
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
