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
