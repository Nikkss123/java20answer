package java20marks;

//File: ShapeTest.java
import java.util.Scanner;

//Abstract class Shape
abstract class Shape {
 abstract double area();
 abstract double volume();
}

//Cylinder class inherits Shape
class Cylinder extends Shape {
 private double radius;
 private double height;

 public Cylinder(double radius, double height) {
     this.radius = radius;
     this.height = height;
 }

 // Surface Area = 2πr² + 2πrh
 @Override
 double area() {
     return 2 * Math.PI * radius * (radius + height);
 }

 // Volume = πr²h
 @Override
 double volume() {
     return Math.PI * radius * radius * height;
 }

 public void display() {
	// TODO Auto-generated method stub
	
 }
}

//Main class
public class ShapeTest12 {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     // Input
     System.out.print("Enter radius of cylinder: ");
     double r = sc.nextDouble();
     System.out.print("Enter height of cylinder: ");
     double h = sc.nextDouble();

     // Create Cylinder object
     Cylinder cyl = new Cylinder(r, h);

     // Output
     System.out.printf("Surface Area of Cylinder: %.2f\n", cyl.area());
     System.out.printf("Volume of Cylinder: %.2f\n", cyl.volume());

     sc.close();
 }
}
