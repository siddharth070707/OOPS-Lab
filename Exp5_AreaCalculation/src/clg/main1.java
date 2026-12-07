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
