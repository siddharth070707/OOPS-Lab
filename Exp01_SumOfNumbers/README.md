# Exp 01 - Sum of numbers from 1 to N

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

### Test Case 1: Normal positive input (n=5)

- **Input:** `5`
- **Expected Output:** Sum from 1 is 5 is: 15
- **Status:** PASS

**Actual Output:**
```text
Enter the number: Sum from 1 is 5 is: 15
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================
```

### Test Case 2: Boundary minimum positive (n=1)

- **Input:** `1`
- **Expected Output:** Sum from 1 is 1 is: 1
- **Status:** PASS

**Actual Output:**
```text
Enter the number: Sum from 1 is 1 is: 1
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================
```

### Test Case 3: Boundary zero (n=0)

- **Input:** `0`
- **Expected Output:** Sum from 1 is 0 is: 0
- **Status:** PASS

**Actual Output:**
```text
Enter the number: Sum from 1 is 0 is: 0
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================
```

### Test Case 4: Even positive input (n=10)

- **Input:** `10`
- **Expected Output:** Sum from 1 is 10 is: 55
- **Status:** PASS

**Actual Output:**
```text
Enter the number: Sum from 1 is 10 is: 55
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================
```

### Test Case 5: Medium positive input (n=50)

- **Input:** `50`
- **Expected Output:** Sum from 1 is 50 is: 1275
- **Status:** PASS

**Actual Output:**
```text
Enter the number: Sum from 1 is 50 is: 1275
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================
```

### Test Case 6: Larger positive input (n=100)

- **Input:** `100`
- **Expected Output:** Sum from 1 is 100 is: 5050
- **Status:** PASS

**Actual Output:**
```text
Enter the number: Sum from 1 is 100 is: 5050
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================
```

### Test Case 7: Large boundary input (n=1000)

- **Input:** `1000`
- **Expected Output:** Sum from 1 is 1000 is: 500500
- **Status:** PASS

**Actual Output:**
```text
Enter the number: Sum from 1 is 1000 is: 500500
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================
```

### Test Case 8: Boundary negative input (n=-1)

- **Input:** `-1`
- **Expected Output:** Input cannot be negative
- **Status:** PASS

**Actual Output:**
```text
Enter the number: Input cannot be negative
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================
```

### Test Case 9: Invalid negative input (n=-5)

- **Input:** `-5`
- **Expected Output:** Input cannot be negative
- **Status:** PASS

**Actual Output:**
```text
Enter the number: Input cannot be negative
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================
```

### Test Case 10: Large negative input (n=-100)

- **Input:** `-100`
- **Expected Output:** Input cannot be negative
- **Status:** PASS

**Actual Output:**
```text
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
