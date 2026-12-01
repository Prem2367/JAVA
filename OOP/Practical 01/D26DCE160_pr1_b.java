import java.util.Scanner;
public class D26DCE160_pr1_b {
    enum MenuOption {
        OPEN_ACCOUNT,
        DEPOSIT,
        WITHDRAW,
        TRANSFER,
        EXIT
    }
    record BankInfo(String customerName, String accountNumber) {
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankInfo customer = new BankInfo("Prem Maniar", "D26DCE160");
        System.out.println("Customer Information:");
        System.out.println(customer);
        System.out.println();
        boolean running = true;
        while (running) {
            System.out.println("========== MiniBank ==========");
            System.out.println("1. Open Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Exit");
            System.out.println("==============================");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            MenuOption option;
            try {
                option = switch (choice) {
                    case 1 -> MenuOption.OPEN_ACCOUNT;
                    case 2 -> MenuOption.DEPOSIT;
                    case 3 -> MenuOption.WITHDRAW;
                    case 4 -> MenuOption.TRANSFER;
                    case 5 -> MenuOption.EXIT;
                    default -> throw new IllegalArgumentException();
                };
            } 
            catch (IllegalArgumentException e) {
                System.out.println("Invalid menu number. Please try again.");
                System.out.println();
                continue;
            }
            switch (option) {
                case OPEN_ACCOUNT -> {
                    System.out.println("Open Account selected.");
                    System.out.println("Account opening feature will be implemented later.");
                }
                case DEPOSIT -> {
                    System.out.println("Deposit selected.");
                    System.out.println("Deposit feature will be implemented later.");
                }
                case WITHDRAW -> {
                    System.out.println("Withdraw selected.");
                    System.out.println("Withdraw feature will be implemented later.");
                }
                case TRANSFER -> {
                    System.out.println("Transfer selected.");
                    System.out.println("Transfer feature will be implemented later.");
                }
                case EXIT -> {
                    System.out.println("Thank you for using MiniBank.");
                    running = false;
                }
            }
            System.out.println();
        }
        sc.close();
    }
}