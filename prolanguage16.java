package java20marks;


//File: EmployeeTest.java
import java.util.Scanner;

//Superclass: Employee
class Employe1 {
 protected String name;
 protected double salary;

 public Employe1(String name, double salary) {
     this.name = name;
     this.salary = salary;
 }
}

//Subclass: Programmer
class Programmer extends Employe1 {
 private String progLanguage;

 public Programmer(String name, double salary, String progLanguage) {
     super(name, salary); // Call superclass constructor
     this.progLanguage = progLanguage;
 }

 public void displayDetails() {
     System.out.println("\n--- Programmer Details ---");
     System.out.println("Name          : " + name);
     System.out.println("Salary        : ₹" + salary);
     System.out.println("Language Used : " + progLanguage);
 }
}

//Main Class
public class prolanguage16 {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     // Input
     System.out.print("Enter Employee Name: ");
     String name = sc.nextLine();

     System.out.print("Enter Salary: ");
     double salary = sc.nextDouble();
     sc.nextLine(); // consume newline

     System.out.print("Enter Programming Language: ");
     String language = sc.nextLine();

     // Create Programmer object
     Programmer prog = new Programmer(name, salary, language);

     // Display Programmer details
     prog.displayDetails();

     sc.close();
 }
}
