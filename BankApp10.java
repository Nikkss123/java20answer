package java20marks;

//File: BankApp.java
import java.util.Scanner;

//Custom Exception
class InsufficientFundException extends Exception {
 public InsufficientFundException(String message) {
     super(message);
 }
}

//SavingAccount Class
class SavingAccount {
 private int acno;
 private String name;
 private double balance;
 private static final double MIN_BALANCE = 500.0;

 public SavingAccount(int acno, String name, double balance) {
     this.acno = acno;
     this.name = name;
     if (balance >= MIN_BALANCE) {
         this.balance = balance;
     } else {
         this.balance = MIN_BALANCE;
         System.out.println("Initial balance less than minimum. Set to ₹500.");
     }
 }

 public void deposit(double amount) {
     if (amount > 0) {
         balance += amount;
         System.out.println("₹" + amount + " deposited successfully.");
     } else {
         System.out.println("Invalid deposit amount.");
     }
 }

 public void withdraw(double amount) throws InsufficientFundException {
     if (amount <= 0) {
         System.out.println("Invalid withdrawal amount.");
         return;
     }
     if (balance - amount < MIN_BALANCE) {
         throw new InsufficientFundException("Withdrawal denied. Minimum balance ₹500 must be maintained.");
     } else {
         balance -= amount;
         System.out.println("₹" + amount + " withdrawn successfully.");
     }
 }

 public void viewBalance() {
     System.out.println("Account No: " + acno + ", Name: " + name + ", Balance: ₹" + balance);
 }
}

//Main Class
public class BankApp10 {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     // Create Account
     System.out.print("Enter Account Number: ");
     int acno = sc.nextInt();
     sc.nextLine();  // consume newline
     System.out.print("Enter Account Holder Name: ");
     String name = sc.nextLine();
     System.out.print("Enter Initial Balance: ");
     double balance = sc.nextDouble();

     SavingAccount acc = new SavingAccount(acno, name, balance);
     acc.viewBalance();

     // Menu Loop
     while (true) {
         System.out.println("\n1. Deposit\n2. Withdraw\n3. View Balance\n4. Exit");
         System.out.print("Choose an option: ");
         int choice = sc.nextInt();

         switch (choice) {
             case 1:
                 System.out.print("Enter deposit amount: ");
                 double depAmt = sc.nextDouble();
                 acc.deposit(depAmt);
                 break;

             case 2:
                 System.out.print("Enter withdrawal amount: ");
                 double wAmt = sc.nextDouble();
                 try {
                     acc.withdraw(wAmt);
                 } catch (InsufficientFundException e) {
                     System.out.println("Exception: " + e.getMessage());
                 }
                 break;

             case 3:
                 acc.viewBalance();
                 break;

             case 4:
                 System.out.println("Exiting. Thank you!");
                 sc.close();
                 return;

             default:
                 System.out.println("Invalid choice. Try again.");
         }
     }
 }
}
