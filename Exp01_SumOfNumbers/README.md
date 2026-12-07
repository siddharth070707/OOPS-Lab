# Exp 01 - Sum of Numbers from 1 to N

Calculates the sum of integers from 1 to N with negative-input validation.

## Program

```java
/* Name: Veerla Nikhil Siddharth */
package heyjava;

import java.util.Scanner;

public class expone {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n = sc.nextInt();
        int sum = 0;

          if (n >= 0) {
              for (int i = 1; i <= n; i++) {
                   sum = sum + i;
              }
              System.out.println("Sum from 1 is " + n + " is: " + sum);
          } else {
              System.out.println("Input cannot be negative");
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

### Output 1 (Valid Input)

```text
Input:
5

Output:
Enter the number: Sum from 1 is 5 is: 15
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================
```

### Output 2 (Negative Input)

```text
Input:
-3

Output:
Enter the number: Input cannot be negative
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================
```

## How to Run

```bash
javac -d bin src/heyjava/expone.java
java -cp bin heyjava.expone
```
