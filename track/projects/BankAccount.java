package track.projects;

public class BankAccount {
    long accountNumber;
    String name;
    double balance;

    public BankAccount(long accountNumber, String name, double balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;
    }

    public void deposite(double Amount) {
        if(Amount > 0) {
            balance += Amount;
            System.out.println("Deposited: " + Amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double Amount) {
        if (Amount > 0 && Amount <= balance) {
            balance -= Amount;
            System.out.println("Withdrawn: " + Amount);
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }

    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Name: " + name);
        System.out.println("Balance: " + balance);
    }

    public static void main(String[] args) {
        BankAccount a1 = new BankAccount(123456789, "Prashu", 500000.00);

        a1.deposite(2500.00);
        a1.withdraw(1200.00);
        a1.displayBalance();
    }
}
