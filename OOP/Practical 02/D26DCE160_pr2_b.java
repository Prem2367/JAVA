import java.util.Scanner;

class Account {

    private final String accountNumber;
    private String ownerName;
    private long balance;
    private boolean active;

    private static int counter = 1;

    public Account(String ownerName, long openingBalance) {
        this.accountNumber = generateAccountNumber();
        this.ownerName = ownerName;
        this.balance = openingBalance;
        this.active = true;
    }

    public Account(String ownerName) {
        this(ownerName, 0);
    }

    private static String generateAccountNumber() {
        return String.format("AC%04d", counter++);
    }

    public void deposit(long amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public boolean withdraw(long amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }

        return false;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public long getBalance() {
        return balance;
    }

    public boolean isActive() {
        return active;
    }
}


record BankInfo(String name, String branch) {
}


class Customer {

    private String name;
    private String email;
    private String mobile;

    private final String customerId;

    private static long customerCounter = 100;

    public Customer(String name, String email, String mobile) {
        this.customerId = generateCustomerId();
        this.name = name;
        this.email = email;
        this.mobile = mobile;
    }

    private static String generateCustomerId() {
        customerCounter++;
        return "CUST" + customerCounter;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getMobile() {
        return mobile;
    }
}


enum MenuOption {
    OPEN_ACCOUNT,
    DEPOSIT,
    WITHDRAW,
    TRANSFER,
    EXIT
}


public class D26DCE160_pr2_b {

    public static void main(String[] args) {

        // Creating accounts
        Account[] accounts = new Account[3];

        accounts[0] = new Account("Riya", 5000);
        accounts[1] = new Account("Aman", 1000);
        accounts[2] = new Account("Neha");

        // Deposit
        accounts[0].deposit(2000);

        // Withdraw
        boolean ok1 = accounts[0].withdraw(3000);
        boolean ok2 = accounts[0].withdraw(10000);

        // Display account details
        System.out.println("Account Details");
        System.out.println("-----------------------------");

        for (Account a : accounts) {

            System.out.println(
                    a.getAccountNumber() + " | "
                    + a.getOwnerName() + " | ₹"
                    + a.getBalance());
        }

        System.out.println();

        System.out.println("Withdraw ₹3000 : " + ok1);
        System.out.println("Withdraw ₹10000 : " + ok2);

        System.out.println();

        // Bank information
        BankInfo info = new BankInfo("MiniBank", "JAMNAGAR");

        System.out.println("==================");
        System.out.println("     " + info.name());
        System.out.println("     Branch : " + info.branch());
        System.out.println("==================");

        Scanner scanner = new Scanner(System.in);

        boolean running = true;

        while (running) {

            printMenu();

            int choice = readChoice(scanner);

            MenuOption option = toOption(choice);

            if (option == null) {

                System.out.println(
                        "\nInvalid Choice! Please enter a number from 1 to 5.\n");

                continue;
            }

            String message = switch (option) {

                case OPEN_ACCOUNT ->
                    "Open Account - Feature will be added later.";

                case DEPOSIT ->
                    "Deposit - Feature will be added later.";

                case WITHDRAW ->
                    "Withdraw - Feature will be added later.";

                case TRANSFER ->
                    "Transfer - Feature will be added later.";

                case EXIT ->
                    "Thank you for using MiniBank!";
            };

            System.out.println("\n" + message + "\n");

            if (option == MenuOption.EXIT) {
                running = false;
            }
        }

        scanner.close();
    }


    private static void printMenu() {

        System.out.println("Please Choose an Option");
        System.out.println("1. Open Account");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Transfer");
        System.out.println("5. Exit");
        System.out.print("Enter Choice (1-5): ");
    }


    private static int readChoice(Scanner scanner) {

        if (scanner.hasNextInt()) {
            return scanner.nextInt();
        }

        scanner.next();
        return -1;
    }


    private static MenuOption toOption(int choice) {

        return switch (choice) {

            case 1 -> MenuOption.OPEN_ACCOUNT;
            case 2 -> MenuOption.DEPOSIT;
            case 3 -> MenuOption.WITHDRAW;
            case 4 -> MenuOption.TRANSFER;
            case 5 -> MenuOption.EXIT;

            default -> null;
        };
    }
}