package java20marks;

//File: EmployeeTest.java
import java.util.Scanner;

//Superclass
class Employe {
 protected String name;
 protected double salary;

 public Employe(String name, double salary) {
     this.name = name;
     this.salary = salary;
 }
}

//Subclass
class Developer extends Employe{
 private String projectName;

 public Developer(String name, double salary, String projectName) {
     super(name, salary);
     this.projectName = projectName;
 }

 public void displayDetails() {
     System.out.println("\nDeveloper Details:");
     System.out.println("Name         : " + name);
     System.out.println("Salary       : ₹" + salary);
     System.out.println("Project Name : " + projectName);
 }
}

//Main class
public class EmployeeTest15 {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     // Input from user
     System.out.print("Enter Employee Name: ");
     String name = sc.nextLine();

     System.out.print("Enter Salary: ");
     double salary = sc.nextDouble();
     sc.nextLine(); // consume newline

     System.out.print("Enter Project Name: ");
     String project = sc.nextLine();

     // Create Developer object
     Developer dev = new Developer(name, salary, project);

     // Display details
     dev.displayDetails();

     sc.close();
 }
}
