abstract class Account {

    protected String accountNumber;
    protected String name;
    protected long balance;

    Account(String accountNumber, String name, long balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;
    }

    abstract double interestRate();

    abstract boolean canWithdraw(long amount);

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Name: " + name);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends Account {

    long minBalance;

    SavingsAccount(String accountNumber, String name,
                   long balance, long minBalance) {
        super(accountNumber, name, balance);
        this.minBalance = minBalance;
    }

    @Override
    double interestRate() {
        return 4.0;
    }

    @Override
    boolean canWithdraw(long amount) {
        return balance - amount >= minBalance;
    }
}

class CurrentAccount extends Account {

    long overdraftLimit;

    CurrentAccount(String accountNumber, String name,
                   long balance, long overdraftLimit) {
        super(accountNumber, name, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    double interestRate() {
        return 0.0;
    }

    @Override
    boolean canWithdraw(long amount) {
        return balance - amount >= -overdraftLimit;
    }
}

class FixedDepositAccount extends Account {

    FixedDepositAccount(String accountNumber, String name,
                        long balance) {
        super(accountNumber, name, balance);
    }

    @Override
    double interestRate() {
        return 7.0;
    }

    @Override
    boolean canWithdraw(long amount) {
        return false;
    }
}

public class D26DCE160_pr5_b {

    public static void main(String[] args) {

        Account[] accounts = {
            new SavingsAccount(
                "SA001",
                "Riya",
                10000,
                5000
            ),

            new CurrentAccount(
                "CA001",
                "Aman",
                2000,
                5000
            ),

            new FixedDepositAccount(
                "FD001",
                "Neha",
                50000
            )
        };

        for (Account account : accounts) {

            System.out.println("-----------------------");

            account.display();

            System.out.println(
                "Interest Rate: "
                + account.interestRate()
                + "%"
            );

            System.out.println(
                "Can withdraw 3000: "
                + account.canWithdraw(3000)
            );

            if (account instanceof SavingsAccount savings) {

                System.out.println(
                    "Minimum Balance: "
                    + savings.minBalance
                );
            }
        }

        System.out.println("-----------------------");
    }
}