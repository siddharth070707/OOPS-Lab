# Exp 05 - Area Calculation (Circle and Rectangle)

Computes the area of a circle and a rectangle rounded to two decimal places.

## Program

```java
package clg;
import java.util.Scanner;

public class main1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

          System.out.print("Enter the radius: ");
          double radius = sc.nextDouble();

          System.out.print("Enter the length: ");
          double length = sc.nextDouble();

          System.out.print("Enter the width: ");
          double width = sc.nextDouble();

          // Rounding to 2 decimal places fixes the .999999998 issue
          double circleArea = Math.round(3.14 * radius * radius * 100.0) / 100.0;
          double rectArea = Math.round(length * width * 100.0) / 100.0;

          System.out.println("Area of Circle = " + circleArea + ", Area of Rectangle = " + rectArea);

          System.out.println();
          System.out.println("================================");
          System.out.println("Name : Veerla Nikhil Siddharth");
          System.out.println("Reg no: 2117250020503");
          System.out.println("===============================");
          sc.close();
     }
}
```

## Output

### Output 1

```text
Input:
5
4
6

Output:
Enter the radius: Enter the length: Enter the width: Area of Circle = 78.5, Area of Rectangle = 24.0

================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
===============================
```

## How to Run

```bash
javac -d bin src/clg/main1.java
java -cp bin clg.main1
```
