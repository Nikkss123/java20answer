package java20marks;

//File: OrderTest.java

import java.util.Scanner;

//Abstract class Order
abstract class Order {
 protected int id;
 protected String description;

 // Abstract methods can be added later if needed
}

//Subclass PurchaseOrder
class PurchaseOrder extends Order {
 private String customerName;

 // Method to accept order details
 public void accept(Scanner sc) {
     System.out.print("Enter Order ID: ");
     id = sc.nextInt();
     sc.nextLine(); // consume newline

     System.out.print("Enter Order Description: ");
     description = sc.nextLine();

     System.out.print("Enter Customer Name: ");
     customerName = sc.nextLine();
 }

 // Method to display order details
 public void display() {
     System.out.println("\n--- Purchase Order Details ---");
     System.out.println("Order ID       : " + id);
     System.out.println("Description    : " + description);
     System.out.println("Customer Name  : " + customerName);
 }
}

//Main class
public class OrderTest19 {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     // Create array for 3 PurchaseOrder objects
     PurchaseOrder[] orders = new PurchaseOrder[3];

     // Accept details
     for (int i = 0; i < orders.length; i++) {
         System.out.println("\nEnter details for Order #" + (i + 1));
         orders[i] = new PurchaseOrder();
         orders[i].accept(sc);
     }

     // Display details
     System.out.println("\n=== All Purchase Orders ===");
     for (PurchaseOrder order : orders) {
         order.display();
     }

     sc.close();
 }
}

