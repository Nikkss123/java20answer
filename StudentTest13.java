package java20marks;


//File: StudentTest.java
import java.util.Scanner;

//Custom Exception Class
class AgeNotWithinRangeException extends Exception {
 public AgeNotWithinRangeException(String message) {
     super(message);
 }
}

//Student Class
class studnt {
 private int rollNo;
 private String name;
 private int age;
 private String course;

 // Parameterized Constructor
 public  void Student(int rollNo, String name, int age, String course) throws AgeNotWithinRangeException {
     if (age < 15 || age > 21) {
         throw new AgeNotWithinRangeException("Age must be between 15 and 21.");
     }

     this.rollNo = rollNo;
     this.name = name;
     this.age = age;
     this.course = course;
 }

 public void display() {
     System.out.println("\nStudent Details:");
     System.out.println("Roll No : " + rollNo);
     System.out.println("Name    : " + name);
     System.out.println("Age     : " + age);
     System.out.println("Course  : " + course);
 }
}

//Main Class
public class StudentTest13 {
 public static void main(String[] args) throws AgeNotWithinRangeException {
     Scanner sc = new Scanner(System.in);

     // Input from user
	 System.out.print("Enter Roll Number: ");
	 int roll = sc.nextInt();
	 sc.nextLine(); // consume newline

	 System.out.print("Enter Name: ");
	 String name = sc.nextLine();

	 System.out.print("Enter Age: ");
	 int age = sc.nextInt();
	 sc.nextLine(); // consume newline

	 
	 // Create Student Object
	 Student s = new Student(roll, name, age);
	 s.display();

     sc.close();
 }
}
