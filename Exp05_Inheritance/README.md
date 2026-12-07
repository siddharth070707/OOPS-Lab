# Exp 05 - Inheritance (Shape, Circle, Rectangle)

## Program

```java
// Name: Veerla Nikhil Siddharth
// Reg no: 2117250020503

package clg;

import java.util.Scanner;

class Shape {
    double area() {
        return 0;
    }
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.round(3.14 * radius * radius * 100.0) / 100.0;
    }
}

class Rectangle extends Shape {
    double length, width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    double area() {
        return Math.round(length * width * 100.0) / 100.0;
    }
}

public class main1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the radius: ");
        double radius = sc.nextDouble();

        System.out.print("Enter the length: ");
        double length = sc.nextDouble();

        System.out.print("Enter the width: ");
        double width = sc.nextDouble();

        if (radius < 0 || length < 0 || width < 0) {
            System.out.println("Invalid input: dimensions cannot be negative.");
        } else {
            Shape circle = new Circle(radius);
            Shape rectangle = new Rectangle(length, width);
            System.out.println("Area of Circle = " + circle.area() + ", Area of Rectangle = " + rectangle.area());
        }

        System.out.println();
        System.out.println("================================");
        System.out.println("Name : Veerla Nikhil Siddharth");
        System.out.println("Reg no: 2117250020503");
        System.out.println("================================");
        sc.close();
    }
}
```

## Output

### Output 1 (Normal Dimensions)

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
================================
```

### Output 2 (Zero and Decimal Edge Case)

```text
Input:
0
2.5
4.2

Output:
Enter the radius: Enter the length: Enter the width: Area of Circle = 0.0, Area of Rectangle = 10.5

================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
================================
```

### Output 3 (Negative Invalid Input)

```text
Input:
-2
4
5

Output:
Enter the radius: Enter the length: Enter the width: Invalid input: dimensions cannot be negative.

================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
================================
```

## How to Run

```bash
javac -d bin src/clg/main1.java
java -cp bin clg.main1
```
