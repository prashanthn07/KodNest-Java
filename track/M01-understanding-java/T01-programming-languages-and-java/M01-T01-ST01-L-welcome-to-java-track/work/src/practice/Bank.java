package practice;

public class Bank {
    String accountHolderName;
    long accountNumber;
    double balance;

   public void displayDetails() {
    System.out.println("Account Holder Name: " + accountHolderName);
    System.out.println("Account Number: " + accountNumber);
    System.out.println("Balance: " + balance);
   }

   public static void main(String[] args) {
     Bank a1 = new Bank();

     a1.accountHolderName = "Prashu";
     a1.accountNumber = 123455667;
     a1.balance = 15000.00;

     a1.displayDetails();
   }
    
}
