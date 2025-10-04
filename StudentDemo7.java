package java20marks;

import java.util.Scanner;

class Student {
    int rollNo;
    String name;
    float percentage;

    // Default constructor
    Student() {
        this.rollNo = 0;
        this.name = "Not Assigned";
        this.percentage = 0.0f;
    }

    // Parameterized constructor
    Student(int rollNo, String name, float percentage) {
        this.rollNo = rollNo;
        this.name = name;
        this.percentage = percentage;
    }

    // Method to display student details
    void display() {
        System.out.println("Roll No: " + this.rollNo);
        System.out.println("Name: " + this.name);
        System.out.println("Percentage: " + this.percentage + "%");
        System.out.println("-------------------------");
    }
}

public class StudentDemo7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Create array to hold 5 students
        Student[] students = new Student[5];

        // Accept details for 5 students
        for (int i = 0; i < 5; i++) {
            System.out.println("\nEnter details for Student " + (i + 1) + ":");

            System.out.print("Enter Roll No: ");
            int rollNo = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            System.out.print("Enter Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter Percentage: ");
            float percentage = scanner.nextFloat();

            // Create student using parameterized constructor
            students[i] = new Student(rollNo, name, percentage);
        }

        // Display all student details
        System.out.println("\n=== Student Details ===");
        for (int i = 0; i < 5; i++) {
            students[i].display();
        }

        scanner.close();
    }
}

