# Exp 02 - Prime number check and range

## Program

```java
/* Name: Veerla Nikhil Siddharth
 * Reg no : 2117250020503*/
package heyjava;
import java.util.Scanner;

public class exp_two {
    public static void main(String[] args) {

          Scanner sc = new Scanner(System.in);

          System.out.println("1. Check Prime");
          System.out.println("2. Range of Prime Numbers");
          System.out.print("Enter your choice: ");

          String choice = sc.next();

          switch (choice) {

                case "1":
                    System.out.print("Enter a number: ");

                     if (sc.hasNextInt()) {
                         int n = sc.nextInt();
                         int count = 0;

                          for (int i = 1; i <= n; i++) {
                              if (n % i == 0)
                                  count++;
                          }

                          if (count == 2)
                               System.out.println(n + " is Prime");
                          else
                               System.out.println(n + " is Not Prime");

                     } else {
                         System.out.println("Invalid input");
                     }

                     break;

                case "2":
                    System.out.print("Enter start and end: ");

                     if (sc.hasNextInt()) {
                         int start = sc.nextInt();

                          if (sc.hasNextInt()) {
                              int end = sc.nextInt();

                                System.out.println("Prime numbers:");

                                for (int n = start; n <= end; n++) {

                                     int count = 0;

                                     for (int i = 1; i <= n; i++) {
                                         if (n % i == 0)
                                             count++;
                                     }

                                     if (count == 2)
                                         System.out.println(n + " ");
                                }

                          } else {
                              System.out.println("Invalid input");

                          }

                     } else {
                         System.out.println("Invalid input");
                     }

                     break;

                default:
                    System.out.println("Invalid choice");
          }

          System.out.println("============================");
          System.out.println("Name: Veerla Nikhil Siddharth");
          System.out.println("Register number: 2117250020503");
          System.out.println("============================");

          sc.close();
     }
}
```

## Output

### Test Case 1: Smallest prime number (2)

- **Input:** `1 | 2`
- **Expected Output:** 2 is Prime
- **Status:** PASS

**Actual Output:**
```text
1. Check Prime
2. Range of Prime Numbers
Enter your choice: Enter a number: 2 is Prime
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================
```

### Test Case 2: Typical odd prime (7)

- **Input:** `1 | 7`
- **Expected Output:** 7 is Prime
- **Status:** PASS

**Actual Output:**
```text
1. Check Prime
2. Range of Prime Numbers
Enter your choice: Enter a number: 7 is Prime
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================
```

### Test Case 3: Composite number (4)

- **Input:** `1 | 4`
- **Expected Output:** 4 is Not Prime
- **Status:** PASS

**Actual Output:**
```text
1. Check Prime
2. Range of Prime Numbers
Enter your choice: Enter a number: 4 is Not Prime
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================
```

### Test Case 4: Boundary input (1)

- **Input:** `1 | 1`
- **Expected Output:** 1 is Not Prime
- **Status:** PASS

**Actual Output:**
```text
1. Check Prime
2. Range of Prime Numbers
Enter your choice: Enter a number: 1 is Not Prime
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================
```

### Test Case 5: Boundary input (0)

- **Input:** `1 | 0`
- **Expected Output:** 0 is Not Prime
- **Status:** PASS

**Actual Output:**
```text
1. Check Prime
2. Range of Prime Numbers
Enter your choice: Enter a number: 0 is Not Prime
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================
```

### Test Case 6: Negative number (-7)

- **Input:** `1 | -7`
- **Expected Output:** -7 is Not Prime
- **Status:** PASS

**Actual Output:**
```text
1. Check Prime
2. Range of Prime Numbers
Enter your choice: Enter a number: -7 is Not Prime
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================
```

### Test Case 7: Invalid non-numeric input (abc)

- **Input:** `1 | abc`
- **Expected Output:** Invalid input
- **Status:** PASS

**Actual Output:**
```text
1. Check Prime
2. Range of Prime Numbers
Enter your choice: Enter a number: Invalid input
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================
```

### Test Case 8: Range of prime numbers (10 to 30)

- **Input:** `2 | 10 30`
- **Expected Output:** Prime numbers: 11, 13, 17, 19, 23, 29
- **Status:** PASS

**Actual Output:**
```text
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

### Test Case 9: Inverted range boundary (20 to 10)

- **Input:** `2 | 20 10`
- **Expected Output:** Prints Prime numbers: header with no primes
- **Status:** PASS

**Actual Output:**
```text
1. Check Prime
2. Range of Prime Numbers
Enter your choice: Enter start and end: Prime numbers:
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================
```

### Test Case 10: Invalid menu choice (9)

- **Input:** `9`
- **Expected Output:** Invalid choice
- **Status:** PASS

**Actual Output:**
```text
1. Check Prime
2. Range of Prime Numbers
Enter your choice: Invalid choice
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================
```

## How to Run

```bash
javac -d bin src/heyjava/exp_two.java
java -cp bin heyjava.exp_two
```
