package java20marks;


//File: StudentCountTest.java

class Student1 {
 private int rollNo;
 private String name;

 // Static variable to count objects
 private static int count = 0;

 // Default Constructor
 public Student1() {
     count++;
     System.out.println("Default constructor called. Total objects: " + count);
 }

 // Parameterized Constructor
 public Student1(int rollNo, String name) {
     this.rollNo = rollNo;
     this.name = name;
     count++;
     System.out.println("Object created using parameterized constructor.");
     System.out.println("Total Student objects created: " + count);
 }

 public void display() {
     System.out.println("Roll No: " + rollNo + ", Name: " + name);
 }

 // Static method to get count
 public static int getObjectCount() {
     return count;
 }
}

//Main Class
public class StudentCountTest17 {
 public static void main(String[] args) {
     // Creating objects using parameterized constructor
     Student1 s1 = new Student1(101, "Alice");
     s1.display();

     Student1 s2 = new Student1(102, "Bob");
     s2.display();

     Student1 s3 = new Student1(103, "Charlie");
     s3.display();

     // Optionally: Create object using default constructor
     Student1 s4 = new Student1();

     System.out.println("\nFinal count of Student objects: " + Student1.getObjectCount());
 }
}
