package java20marks;


import java.util.Scanner;

class Employee {
    int id;
    String name;
    double salary;

    // Constructor
    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

	public Employee(Object id2, String name2, double salary2) {
		// TODO Auto-generated constructor stub
	}
}

public class EmployeeMaxSalary6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input number of employees
        System.out.print("Enter number of employees: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        // Create array of Employee objects
        Employee[] employees = new Employee[n];

        // Input employee details
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for employee " + (i + 1) + ":");

            System.out.print("ID: ");
            int id = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            System.out.print("Name: ");
            String name = scanner.nextLine();

            System.out.print("Salary: ");
            double salary = scanner.nextDouble();
            scanner.nextLine(); // Consume newline

            // Create new employee object and add to array
            employees[i] = new Employee(id, name, salary);
        }

        // Find employee with maximum salary
        Employee maxSalaryEmp = employees[0];

        for (int i = 1; i < n; i++) {
            if (employees[i].salary > maxSalaryEmp.salary) {
                maxSalaryEmp = employees[i];
            }
        }

        // Display result
        System.out.println("\nEmployee with highest salary:");
        System.out.println("Name: " + maxSalaryEmp.name);
        System.out.println("ID: " + maxSalaryEmp.id);
        System.out.println("Salary: " + maxSalaryEmp.salary);

        scanner.close();
    }
}
