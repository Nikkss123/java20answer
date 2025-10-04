package java20marks;

//File: CustomerDataWriter.java
import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class CustomerDataWriter11 {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     String fileName = "customers.dat"; // Binary file to store customer data

     try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(fileName))) {
         System.out.print("Enter number of customers: ");
         int n = sc.nextInt();
         sc.nextLine(); // consume newline

         for (int i = 1; i <= n; i++) {
             System.out.println("\nEnter details for Customer " + i + ":");

             System.out.print("Customer ID: ");
             int cid = sc.nextInt();
             sc.nextLine(); // consume newline

             System.out.print("Customer Name: ");
             String cname = sc.nextLine();

             System.out.print("Address: ");
             String address = sc.nextLine();

             System.out.print("Mobile Number: ");
             String mobile = sc.nextLine();

             // Writing to file
             dos.writeInt(cid);
             dos.writeUTF(cname);
             dos.writeUTF(address);
             dos.writeUTF(mobile);
         }

         System.out.println("\nCustomer details saved successfully to '" + fileName + "'.");

     } catch (IOException e) {
         System.out.println("Error writing to file: " + e.getMessage());
     }

     sc.close();
 }
}

