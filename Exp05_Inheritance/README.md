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

### Test Case 1: Normal integer dimensions (5, 4, 6)

- **Input:** `5 | 4 | 6`
- **Expected Output:** Area of Circle = 78.5, Area of Rectangle = 24.0
- **Status:** PASS

**Actual Output:**
```text
Enter the radius: Enter the length: Enter the width: Area of Circle = 78.5, Area of Rectangle = 24.0

================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
================================
```

### Test Case 2: Unit dimensions (1, 1, 1)

- **Input:** `1 | 1 | 1`
- **Expected Output:** Area of Circle = 3.14, Area of Rectangle = 1.0
- **Status:** PASS

**Actual Output:**
```text
Enter the radius: Enter the length: Enter the width: Area of Circle = 3.14, Area of Rectangle = 1.0

================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
================================
```

### Test Case 3: Decimal dimensions (2.5, 3.5, 4.2)

- **Input:** `2.5 | 3.5 | 4.2`
- **Expected Output:** Area of Circle = 19.63, Area of Rectangle = 14.7
- **Status:** PASS

**Actual Output:**
```text
Enter the radius: Enter the length: Enter the width: Area of Circle = 19.63, Area of Rectangle = 14.7

================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
================================
```

### Test Case 4: Zero circle radius boundary (0, 4, 5)

- **Input:** `0 | 4 | 5`
- **Expected Output:** Area of Circle = 0.0, Area of Rectangle = 20.0
- **Status:** PASS

**Actual Output:**
```text
Enter the radius: Enter the length: Enter the width: Area of Circle = 0.0, Area of Rectangle = 20.0

================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
================================
```

### Test Case 5: Zero rectangle side boundary (3, 0, 5)

- **Input:** `3 | 0 | 5`
- **Expected Output:** Area of Circle = 28.26, Area of Rectangle = 0.0
- **Status:** PASS

**Actual Output:**
```text
Enter the radius: Enter the length: Enter the width: Area of Circle = 28.26, Area of Rectangle = 0.0

================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
================================
```

### Test Case 6: All zeros boundary (0, 0, 0)

- **Input:** `0 | 0 | 0`
- **Expected Output:** Area of Circle = 0.0, Area of Rectangle = 0.0
- **Status:** PASS

**Actual Output:**
```text
Enter the radius: Enter the length: Enter the width: Area of Circle = 0.0, Area of Rectangle = 0.0

================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
================================
```

### Test Case 7: Large dimensions (100, 250, 40)

- **Input:** `100 | 250 | 40`
- **Expected Output:** Area of Circle = 31400.0, Area of Rectangle = 10000.0
- **Status:** PASS

**Actual Output:**
```text
Enter the radius: Enter the length: Enter the width: Area of Circle = 31400.0, Area of Rectangle = 10000.0

================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
================================
```

### Test Case 8: Negative radius invalid (-2, 4, 5)

- **Input:** `-2 | 4 | 5`
- **Expected Output:** Invalid input: dimensions cannot be negative.
- **Status:** PASS

**Actual Output:**
```text
Enter the radius: Enter the length: Enter the width: Invalid input: dimensions cannot be negative.

================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
================================
```

### Test Case 9: Negative length invalid (3, -4, 5)

- **Input:** `3 | -4 | 5`
- **Expected Output:** Invalid input: dimensions cannot be negative.
- **Status:** PASS

**Actual Output:**
```text
Enter the radius: Enter the length: Enter the width: Invalid input: dimensions cannot be negative.

================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
================================
```

### Test Case 10: Negative width invalid (3, 4, -5)

- **Input:** `3 | 4 | -5`
- **Expected Output:** Invalid input: dimensions cannot be negative.
- **Status:** PASS

**Actual Output:**
```text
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
