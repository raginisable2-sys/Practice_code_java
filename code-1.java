package pr4;
import java.util.Scanner;
 
class InsufficientBalanceException extends Exception {
public InsufficientBalanceException(String message) {
super(message);
}
}
 
class CutosAccount {
private int accountNumber; private String name; private double balance;
private static int userCount;
 
static {
System.out.println("ATM System Started");
}
 
CutosAccount(int accountNumber, String name, double balance) {
this.accountNumber = accountNumber;
this.name = name; this.balance = balance; userCount++;
}
 
public void deposit(double amount) {
if (amount <= 0) {
throw new IllegalArgumentException("Invalid deposit amount");
}
 
balance = balance + amount; System.out.println("Amount deposited: Rs. " + amount);
}
 
public void withdraw(double amount) throws InsufficientBalanceException {
if (amount > balance) {
throw new InsufficientBalanceException("Insufficient Balance");
}
 
if (amount <= 0) {
throw new IllegalArgumentException("Invalid withdrawal amount");
}
 
balance = balance - amount; System.out.println("Amount withdrawn: Rs. " + amount);
}
 
public void checkBalance() {
System.out.println("Current Balance: Rs. " + balance);
}
 
public static void displayUserCount() { System.out.println("Total ATM users: " + userCount);
}
}
 
public class Main {
public static void main(String[] args) {
 
Scanner sc = new Scanner(System.in);
CutosAccount acc = new CutosAccount(101, "Tiya", 5000);
 
int choice;
 
do {
System.out.println("\n=== ATM MENU ==="); System.out.println("1. Deposit"); System.out.println("2. Withdraw"); System.out.println("3. Check Balance"); System.out.println("4. Exit"); System.out.print("Enter your choice: ");
 
choice = sc.nextInt();
 
try {
switch (choice) {
 
case 1:
System.out.print("Enter deposit amount: "); double deposit = sc.nextDouble(); acc.deposit(deposit);
break;
 
case 2:
System.out.print("Enter withdrawal amount: ");

double withdraw = sc.nextDouble(); acc.withdraw(withdraw);
break;
 
case 3:
acc.checkBalance();
break;
 
case 4:
System.out.println("Thank you for using ATM!");
break;
 
default:
System.out.println("Invalid choice!");
}
 
} catch (InsufficientBalanceException e) { System.out.println("Error: " + e.getMessage());
 
} catch (IllegalArgumentException e) { System.out.println("Error: " + e.getMessage());
 
} catch (Exception e) {
System.out.println("Unexpected Error: " + e.getMessage());
}
 
} while (choice != 4);
 
CutosAccount.displayUserCount(); sc.close();
}
}
