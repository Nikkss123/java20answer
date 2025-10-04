package java20marks;

//File: EmployeeTest.java
class Employee3{
 private int id;
 private String name;
 private String deptName;
 private double salary;

 // Static variable to count objects
 private static int count = 0;

 // Default constructor
 public Employee3() {
     this.id = 0;
     this.name = "Not Set";
     this.deptName = "Not Set";
     this.salary = 0.0;
     count++;
     System.out.println("Default constructor called.");
     display();
     System.out.println("Total Employee objects created: " + count + "\n");
 }

 // Parameterized constructor using 'this'
 public Employee3(int id, String name, String deptName, double salary) {
     this.id = id;
     this.name = name;
     this.deptName = deptName;
     this.salary = salary;
     count++;
     System.out.println("Parameterized constructor called.");
     display();
     System.out.println("Total Employee objects created: " + count + "\n");
 }

 // Method to display employee details
 public void display() {
     System.out.println("Employee Details:");
     System.out.println("ID        : " + this.id);
     System.out.println("Name      : " + this.name);
     System.out.println("Dept Name : " + this.deptName);
     System.out.println("Salary    : ₹" + this.salary);
 }

 // Static method to get current count
 public static int getObjectCount() {
     return count;
 }
}

//Main class
public class EmployeeTest20 {
 public static void main(String[] args) {

     // Create objects using parameterized constructor
     Employee3 e1 = new Employee3(101, "Alice", "HR", 45000);
     Employee3 e2 = new Employee3(102, "Bob", "IT", 60000);
     Employee3 e3 = new Employee3(103, "Charlie", "Finance", 55000);

     // Optional: create using default constructor
     Employee3 e4 = new Employee3();

     System.out.println("Final Total Employee objects created: " + Employee3.getObjectCount());
 }
}

