# Exp 07 - Exception handling (divide by zero)

## Program

```java
package record;

import java.util.InputMismatchException;
import java.util.Scanner;

public class exp7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

          System.out.println("Veerla Nikhil Siddharth");
          System.out.println("2117250020503");

          try {
              System.out.print("Enter two numbers: ");
              int a = sc.nextInt();
              int b = sc.nextInt();

                if (b == 0)
                     System.out.println("Cannot divide by zero");
                else
                     System.out.println("Quotient = " + (a / b));

          } catch (ArithmeticException e) {
              System.out.println("Error: Division by zero is not allowed.");
          } catch (InputMismatchException e) {
              System.out.println("Invalid Input");
          } finally {
              System.out.println("Program execution completed");
          }

          sc.close();
     }
}
```

## Output

### Output 1 (Valid Division)

```text
Input:
20 4

Output:
Veerla Nikhil Siddharth
2117250020503
Enter two numbers: Quotient = 5
Program execution completed
```

### Output 2 (Negative Division)

```text
Input:
-20 4

Output:
Veerla Nikhil Siddharth
2117250020503
Enter two numbers: Quotient = -5
Program execution completed
```

### Output 3 (Divide by Zero)

```text
Input:
10 0

Output:
Veerla Nikhil Siddharth
2117250020503
Enter two numbers: Cannot divide by zero
Program execution completed
```

### Output 4 (Non-Numeric Invalid Input)

```text
Input:
10 abc

Output:
Veerla Nikhil Siddharth
2117250020503
Enter two numbers: Invalid Input
Program execution completed
```

## How to Run

```bash
javac -d bin src/record/exp7.java
java -cp bin record.exp7
```
