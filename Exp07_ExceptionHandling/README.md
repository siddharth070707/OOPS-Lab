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

### Test Case 1: Normal exact integer division (20 / 4)

- **Input:** `20 4`
- **Expected Output:** Quotient = 5, Program execution completed
- **Status:** PASS

**Actual Output:**
```text
Veerla Nikhil Siddharth
2117250020503
Enter two numbers: Quotient = 5
Program execution completed
```

### Test Case 2: Integer truncation division (7 / 2)

- **Input:** `7 2`
- **Expected Output:** Quotient = 3, Program execution completed
- **Status:** PASS

**Actual Output:**
```text
Veerla Nikhil Siddharth
2117250020503
Enter two numbers: Quotient = 3
Program execution completed
```

### Test Case 3: Zero numerator boundary (0 / 5)

- **Input:** `0 5`
- **Expected Output:** Quotient = 0, Program execution completed
- **Status:** PASS

**Actual Output:**
```text
Veerla Nikhil Siddharth
2117250020503
Enter two numbers: Quotient = 0
Program execution completed
```

### Test Case 4: Negative numerator (-20 / 4)

- **Input:** `-20 4`
- **Expected Output:** Quotient = -5, Program execution completed
- **Status:** PASS

**Actual Output:**
```text
Veerla Nikhil Siddharth
2117250020503
Enter two numbers: Quotient = -5
Program execution completed
```

### Test Case 5: Negative denominator (20 / -4)

- **Input:** `20 -4`
- **Expected Output:** Quotient = -5, Program execution completed
- **Status:** PASS

**Actual Output:**
```text
Veerla Nikhil Siddharth
2117250020503
Enter two numbers: Quotient = -5
Program execution completed
```

### Test Case 6: Both operands negative (-20 / -4)

- **Input:** `-20 -4`
- **Expected Output:** Quotient = 5, Program execution completed
- **Status:** PASS

**Actual Output:**
```text
Veerla Nikhil Siddharth
2117250020503
Enter two numbers: Quotient = 5
Program execution completed
```

### Test Case 7: Divide by zero (10 / 0)

- **Input:** `10 0`
- **Expected Output:** Cannot divide by zero, Program execution completed
- **Status:** PASS

**Actual Output:**
```text
Veerla Nikhil Siddharth
2117250020503
Enter two numbers: Cannot divide by zero
Program execution completed
```

### Test Case 8: Zero divided by zero (0 / 0)

- **Input:** `0 0`
- **Expected Output:** Cannot divide by zero, Program execution completed
- **Status:** PASS

**Actual Output:**
```text
Veerla Nikhil Siddharth
2117250020503
Enter two numbers: Cannot divide by zero
Program execution completed
```

### Test Case 9: Non-numeric first operand (abc 4)

- **Input:** `abc 4`
- **Expected Output:** Invalid Input, Program execution completed
- **Status:** PASS

**Actual Output:**
```text
Veerla Nikhil Siddharth
2117250020503
Enter two numbers: Invalid Input
Program execution completed
```

### Test Case 10: Non-numeric second operand (10 xyz)

- **Input:** `10 xyz`
- **Expected Output:** Invalid Input, Program execution completed
- **Status:** PASS

**Actual Output:**
```text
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
