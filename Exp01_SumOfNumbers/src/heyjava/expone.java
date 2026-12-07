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
