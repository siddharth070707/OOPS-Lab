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

### Output 1

![Output 1](output/1.png)

### Output 2

![Output 2](output/2.png)

### Output 3

![Output 3](output/3.png)

### Output 4

![Output 4](output/4.png)

### Output 5

![Output 5](output/5.png)

### Output 6

![Output 6](output/6.png)

### Output 7

![Output 7](output/7.png)

### Output 8

![Output 8](output/8.png)

### Output 9

![Output 9](output/9.png)

### Output 10

![Output 10](output/10.png)
