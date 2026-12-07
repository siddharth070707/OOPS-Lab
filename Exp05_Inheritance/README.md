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
