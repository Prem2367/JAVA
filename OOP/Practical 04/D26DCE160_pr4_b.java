import java.util.regex.Pattern;

public class D26DCE160_pr4_b {

    static class Validator {

        private static final Pattern MOBILE =
                Pattern.compile("^[6-9][0-9]{9}$");

        private static final Pattern EMAIL =
                Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

        private static final Pattern PAN =
                Pattern.compile("^[A-Z]{5}[0-9]{4}[A-Z]$");

        private static final Pattern IFSC =
                Pattern.compile("^[A-Z]{4}0[A-Z0-9]{6}$");

        public static boolean isValidMobile(String mobile) {
            return MOBILE.matcher(mobile).matches();
        }

        public static boolean isValidEmail(String email) {
            return EMAIL.matcher(email).matches();
        }

        public static boolean isValidPan(String pan) {
            return PAN.matcher(pan).matches();
        }

        public static boolean isValidIfsc(String ifsc) {
            return IFSC.matcher(ifsc).matches();
        }
    }

    enum TransactionType {
        DEPOSIT,
        WITHDRAW,
        TRANSFER
    }

    record Command(
            TransactionType type,
            String accountNumber,
            long amount
    ) {
    }

    static class CommandParser {

        public static Command parse(String line) {

            String[] parts = line.split(" ");

            TransactionType type =
                    TransactionType.valueOf(parts[0]);

            String accountNumber = parts[1];

            long amount = Long.parseLong(parts[2]);

            return new Command(type, accountNumber, amount);
        }
    }

    static class Account {

        private String accountNumber;
        private String name;
        private long balance;

        public Account(String accountNumber, String name, long balance) {
            this.accountNumber = accountNumber;
            this.name = name;
            this.balance = balance;
        }

        public String getAccountNumber() {
            return accountNumber;
        }

        public String getName() {
            return name;
        }

        public long getBalance() {
            return balance;
        }
    }

    static class StatementFormatter {

        public static String buildStatement(Account account) {

            StringBuilder statement = new StringBuilder();

            statement.append("Account Statement\n");

            statement.append("Account Number: ")
                    .append(account.getAccountNumber())
                    .append("\n");

            statement.append("Name: ")
                    .append(account.getName())
                    .append("\n");

            statement.append("Balance: ")
                    .append(account.getBalance())
                    .append("\n");

            return statement.toString();
        }
    }

    public static void main(String[] args) {

        System.out.println("Mobile:");
        System.out.println(
                Validator.isValidMobile("9876543210"));
        System.out.println(
                Validator.isValidMobile("12345"));

        System.out.println("\nEmail:");
        System.out.println(
                Validator.isValidEmail("riya@gmail.com"));
        System.out.println(
                Validator.isValidEmail("riya@"));

        System.out.println("\nPAN:");
        System.out.println(
                Validator.isValidPan("ABCDE1234F"));
        System.out.println(
                Validator.isValidPan("ABC123"));

        System.out.println("\nIFSC:");
        System.out.println(
                Validator.isValidIfsc("SBIN0001234"));
        System.out.println(
                Validator.isValidIfsc("SBI123"));

        System.out.println("\nCommand:");

        String line = "DEPOSIT AC0001 500";

        Command command = CommandParser.parse(line);

        System.out.println("Type: " + command.type());
        System.out.println("Account: " + command.accountNumber());
        System.out.println("Amount: " + command.amount());

        System.out.println("\nStatement:");

        Account account =
                new Account("AC0001", "Riya", 5000);

        System.out.println(
                StatementFormatter.buildStatement(account));
    }
}