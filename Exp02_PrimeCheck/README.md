# Exp 02 - Prime Number Check and Range Listing

Menu-driven program to check primality of a number or list primes in a range.

## Program

```java
/* Name: Veerla Nikhil Siddharth
 * Reg no : 2117250020503*/
package heyjava;
import java.util.Scanner;

public class exp_two {
    public static void main(String[] args) {

          Scanner sc = new Scanner(System.in);

          System.out.println("1. Check Prime");
          System.out.println("2. Range of Prime Numbers");
          System.out.print("Enter your choice: ");

          String choice = sc.next();

          switch (choice) {

                case "1":
                    System.out.print("Enter a number: ");

                     if (sc.hasNextInt()) {
                         int n = sc.nextInt();
                         int count = 0;

                          for (int i = 1; i <= n; i++) {
                              if (n % i == 0)
                                  count++;
                          }

                          if (count == 2)
                               System.out.println(n + " is Prime");
                          else
                               System.out.println(n + " is Not Prime");

                     } else {
                         System.out.println("Invalid input");
                     }

                     break;

                case "2":
                    System.out.print("Enter start and end: ");

                     if (sc.hasNextInt()) {
                         int start = sc.nextInt();

                          if (sc.hasNextInt()) {
                              int end = sc.nextInt();

                                System.out.println("Prime numbers:");

                                for (int n = start; n <= end; n++) {

                                     int count = 0;

                                     for (int i = 1; i <= n; i++) {
                                         if (n % i == 0)
                                             count++;
                                     }

                                     if (count == 2)
                                         System.out.println(n + " ");
                                }

                          } else {
                              System.out.println("Invalid input");

                          }

                     } else {
                         System.out.println("Invalid input");
                     }

                     break;

                default:
                    System.out.println("Invalid choice");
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

### Output 1 (Check Prime)

```text
Input:
1
7

Output:
1. Check Prime
2. Range of Prime Numbers
Enter your choice: Enter a number: 7 is Prime
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================
```

### Output 2 (Range of Primes)

```text
Input:
2
10 30

Output:
1. Check Prime
2. Range of Prime Numbers
Enter your choice: Enter start and end: Prime numbers:
11 
13 
17 
19 
23 
29 
============================
Name: Veerla Nikhil Siddharth
Register number: 2117250020503
============================
```

## How to Run

```bash
javac -d bin src/heyjava/exp_two.java
java -cp bin heyjava.exp_two
```
