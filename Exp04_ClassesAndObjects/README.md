# Exp 04 - Classes and objects (Car)

## Program

```java
package clg;

import java.util.Scanner;

class Car {
    String model, color;
    boolean running;

     Car(String m, String c) {
         model = m;
         color = c;
     }

     void start() {
         running = true;
         System.out.println(model + " (" + color + ") has started.");
     }

     void stop() {
         running = false;
         System.out.println(model + " (" + color + ") has stopped.");
     }
}

public class Car1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

          System.out.print("Enter number of cars: ");
          int n = sc.nextInt();
          sc.nextLine();

          Car[] cars = new Car[n];

          for (int i = 0; i < n; i++) {
              System.out.print("Enter car model: ");
              String m = sc.nextLine();

                System.out.print("Enter car color: ");
                String c = sc.nextLine();

                cars[i] = new Car(m.isEmpty() ? null : m,
                                  c.isEmpty() ? null : c);
          }

          String choice = "";

          while (!choice.equalsIgnoreCase("exit")) {
              System.out.print("\nEnter 'start', 'stop', 'change' or 'exit': ");
              choice = sc.nextLine();

                if (choice.equalsIgnoreCase("start")) {
                    for (Car x : cars)
                        x.start();
                }
                else if (choice.equalsIgnoreCase("stop")) {
                    for (Car x : cars)
                        x.stop();
                }
                else if (choice.equalsIgnoreCase("change")) {
                    System.out.print("Enter new color: ");
                    String c = sc.nextLine();

                     if (c.isEmpty())
                         c = null;

                     for (Car x : cars)

                        x.color = c;
                }
                else if (!choice.equalsIgnoreCase("exit")) {
                    System.out.println("Invalid choice.");
                }
          }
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

### Test Case 1: Single car start and exit

- **Input:** `1 | Tesla | Red | start | exit`
- **Expected Output:** Tesla (Red) has started.
- **Status:** PASS

**Actual Output:**
```text
Enter number of cars: Enter car model: Enter car color: 
Enter 'start', 'stop', 'change' or 'exit': Tesla (Red) has started.

Enter 'start', 'stop', 'change' or 'exit': 
================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
===============================
```

### Test Case 2: Single car stop and exit

- **Input:** `1 | BMW | Black | stop | exit`
- **Expected Output:** BMW (Black) has stopped.
- **Status:** PASS

**Actual Output:**
```text
Enter number of cars: Enter car model: Enter car color: 
Enter 'start', 'stop', 'change' or 'exit': BMW (Black) has stopped.

Enter 'start', 'stop', 'change' or 'exit': 
================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
===============================
```

### Test Case 3: Multiple cars start and stop

- **Input:** `2 | Honda | Red | Toyota | Blue | start | stop | exit`
- **Expected Output:** Both cars start and stop in order
- **Status:** PASS

**Actual Output:**
```text
Enter number of cars: Enter car model: Enter car color: Enter car model: Enter car color: 
Enter 'start', 'stop', 'change' or 'exit': Honda (Red) has started.
Toyota (Blue) has started.

Enter 'start', 'stop', 'change' or 'exit': Honda (Red) has stopped.
Toyota (Blue) has stopped.

Enter 'start', 'stop', 'change' or 'exit': 
================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
===============================
```

### Test Case 4: Change car color then start

- **Input:** `1 | Audi | White | change | Silver | start | exit`
- **Expected Output:** Audi (Silver) has started.
- **Status:** PASS

**Actual Output:**
```text
Enter number of cars: Enter car model: Enter car color: 
Enter 'start', 'stop', 'change' or 'exit': Enter new color: 
Enter 'start', 'stop', 'change' or 'exit': Audi (Silver) has started.

Enter 'start', 'stop', 'change' or 'exit': 
================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
===============================
```

### Test Case 5: Change car color to empty string (null)

- **Input:** `1 | Ford | Green | change |  | start | exit`
- **Expected Output:** Ford (null) has started.
- **Status:** PASS

**Actual Output:**
```text
Enter number of cars: Enter car model: Enter car color: 
Enter 'start', 'stop', 'change' or 'exit': Enter new color: 
Enter 'start', 'stop', 'change' or 'exit': Ford (null) has started.

Enter 'start', 'stop', 'change' or 'exit': 
================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
===============================
```

### Test Case 6: Empty model and color on creation

- **Input:** `1 |  |  | start | exit`
- **Expected Output:** null (null) has started.
- **Status:** PASS

**Actual Output:**
```text
Enter number of cars: Enter car model: Enter car color: 
Enter 'start', 'stop', 'change' or 'exit': null (null) has started.

Enter 'start', 'stop', 'change' or 'exit': 
================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
===============================
```

### Test Case 7: Case-insensitive commands (START, STOP, EXIT)

- **Input:** `1 | Kia | Yellow | START | STOP | EXIT`
- **Expected Output:** Kia (Yellow) starts and stops
- **Status:** PASS

**Actual Output:**
```text
Enter number of cars: Enter car model: Enter car color: 
Enter 'start', 'stop', 'change' or 'exit': Kia (Yellow) has started.

Enter 'start', 'stop', 'change' or 'exit': Kia (Yellow) has stopped.

Enter 'start', 'stop', 'change' or 'exit': 
================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
===============================
```

### Test Case 8: Invalid menu command handling

- **Input:** `1 | Tata | Blue | drive | exit`
- **Expected Output:** Invalid choice.
- **Status:** PASS

**Actual Output:**
```text
Enter number of cars: Enter car model: Enter car color: 
Enter 'start', 'stop', 'change' or 'exit': Invalid choice.

Enter 'start', 'stop', 'change' or 'exit': 
================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
===============================
```

### Test Case 9: Zero cars boundary

- **Input:** `0 | start | exit`
- **Expected Output:** No car output printed; exits cleanly
- **Status:** PASS

**Actual Output:**
```text
Enter number of cars: 
Enter 'start', 'stop', 'change' or 'exit': 
Enter 'start', 'stop', 'change' or 'exit': 
================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
===============================
```

### Test Case 10: Immediate exit without actions

- **Input:** `1 | Swift | Grey | exit`
- **Expected Output:** Prints student footer and exits cleanly
- **Status:** PASS

**Actual Output:**
```text
Enter number of cars: Enter car model: Enter car color: 
Enter 'start', 'stop', 'change' or 'exit': 
================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
===============================
```

## How to Run

```bash
javac -d bin src/clg/Car1.java
java -cp bin clg.Car1
```
