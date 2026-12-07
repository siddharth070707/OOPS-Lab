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

### Output 1 (Normal Car Operations)

```text
Input:
2
Honda Civic
Red
Toyota Camry
Blue
start
change
Black
start
stop
exit

Output:
Enter number of cars: Enter car model: Enter car color: Enter car model: Enter car color: 
Enter 'start', 'stop', 'change' or 'exit': Honda Civic (Red) has started.
Toyota Camry (Blue) has started.

Enter 'start', 'stop', 'change' or 'exit': Enter new color: 
Enter 'start', 'stop', 'change' or 'exit': Honda Civic (Black) has started.
Toyota Camry (Black) has started.

Enter 'start', 'stop', 'change' or 'exit': Honda Civic (Black) has stopped.
Toyota Camry (Black) has stopped.

Enter 'start', 'stop', 'change' or 'exit': 
================================
Name : Veerla Nikhil Siddharth
Reg no: 2117250020503
===============================
```

### Output 2 (Empty Fields & Invalid Command)

```text
Input:
1


start
drive
stop
exit

Output:
Enter number of cars: Enter car model: Enter car color: 
Enter 'start', 'stop', 'change' or 'exit': null (null) has started.

Enter 'start', 'stop', 'change' or 'exit': Invalid choice.

Enter 'start', 'stop', 'change' or 'exit': null (null) has stopped.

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
