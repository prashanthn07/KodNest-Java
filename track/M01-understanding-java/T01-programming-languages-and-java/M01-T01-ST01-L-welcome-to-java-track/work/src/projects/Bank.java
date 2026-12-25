package Projects;

public class Bank {
    int accountNo;
    String name;
    double balance;

    Bank(int accountNo, String name, double balance) {
        this.accountNo = accountNo;
        this.name = name;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance = balance + amount;
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    void display() {
        System.out.println("Account No: " + accountNo);
        System.out.println("Name: " + name);
        System.out.println("Balance: " + balance);
    }

    public static void main(String[] args) {
        Bank b = new Bank(101, "Prashanth", 5000);

        b.deposit(2000);
        b.withdraw(1000);
        b.display();
    }
}
