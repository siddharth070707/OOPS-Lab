package three;

import java.util.Scanner;

public class fibo {
    static int count = 0;

     static int fibonacci(int n) {
         count++;
         if (n <= 1)
             return n;
         return fibonacci(n - 1) + fibonacci(n - 2);
     }

     public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

          System.out.println("1. Fibonacci series");
          System.out.println("2. Fibonacci term");
          System.out.println("3. Number of calls");

          System.out.print("Enter your choice: ");
          int ch = sc.nextInt();

          System.out.print("Enter n: ");
          int n = sc.nextInt();

          if (n <= 0) {
              System.out.println("Invalid input");
              sc.close();
              return;
          }

          if (ch == 1) {
              System.out.print("Fibonacci sequence: ");
              for (int i = 0; i < n; i++)
                  System.out.print(fibonacci(i) + " ");
          } else if (ch == 2) {
              System.out.println("Fibonacci value = " + fibonacci(n));
          } else if (ch == 3) {
              count = 0;
              fibonacci(n);
              System.out.println("Function Calls = " + count);
          } else {
              System.out.println("Invalid choice");
          }

          System.out.println();
          System.out.println("====================================");
          System.out.println("Name : Veerla Nikhil Siddharth");
          System.out.println("Reg no: 2117250020503");
          System.out.println("====================================");

          sc.close();
     }
}
