package java20marks;


//Superclass
class Point {
 int x, y;

 // Default constructor
 public Point() {
     x = 0;
     y = 0;
 }

 // Parameterized constructor
 public Point(int x, int y) {
     this.x = x;
     this.y = y;
 }

 // Display method
 public void display() {
     System.out.println("Point Coordinates: (" + x + ", " + y + ")");
 }
}

//Subclass
class ColorPoint extends Point {
 String color;

 // Constructor
 public ColorPoint(int x, int y, String color) {
     super(x, y); // Call superclass constructor
     this.color = color;
 }

 // Override display method
 @Override
 public void display() {
     super.display(); // Call parent display
     System.out.println("Color: " + color);
 }
}

//Main class
public class PointTest5 {
 public static void main(String[] args) {
     // Using default constructor
     Point p1 = new Point();
     System.out.println("Default Point:");
     p1.display();

     // Using parameterized constructor
     Point p2 = new Point(3, 4);
     System.out.println("\nParameterized Point:");
     p2.display();

     // Using ColorPoint subclass
     ColorPoint cp = new ColorPoint(5, 7, "Red");
     System.out.println("\nColorPoint:");
     cp.display();
 }
}
