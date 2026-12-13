package practiceLevel2;

public class Bank {
    String accountHolder;
    double balance;

    void deposit(double amount) {
        this.balance += amount;
        System.out.println("Deposit: " + amount);
    }

    void displayBalance() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
    }

    public static void main(String[] args) {
     Bank b1 = new Bank();
     b1.accountHolder = "Prashu";
     b1.balance = 19000;
     b1.deposit(50000);

     b1.displayBalance();
    }
}