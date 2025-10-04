package java20marks;

//File: OperationTest.java
import java.util.Scanner;

//Interface Operation
interface Operation {
 double PI = 3.142; // constant

 double area();
 double volume();
}

//Cylinder class implementing Operation
class cylinder2 implements Operation {
 private double radius;
 private double height;

 public cylinder2(double radius, double height) {
     this.radius = radius;
     this.height = height;
 }

 // Surface Area = 2πr² + 2πrh
 @Override
 public double area() {
     return 2 * PI * radius * (radius + height);
 }

 // Volume = πr²h
 @Override
 public double volume() {
     return PI * radius * radius * height;
 }

 public void display() {
     System.out.printf("Surface Area of Cylinder: %.2f\n", area());
     System.out.printf("Volume of Cylinder: %.2f\n", volume());
 }
}

//Main class
public class OperationTest14 {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     // Input
     System.out.print("Enter radius: ");
     double r = sc.nextDouble();
     System.out.print("Enter height: ");
     double h = sc.nextDouble();

     // Create Cylinder object
     Cylinder cyl = new Cylinder(r, h);

     // Display area and volume
     cyl.display();

     sc.close();
 }
}

