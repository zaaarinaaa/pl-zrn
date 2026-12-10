import java.util.*;

public class Ass8_5 {

    static class BankAccount {
        private String accountNumber;
        private int balance;

        public BankAccount(String accountNumber, int balance) {
            this.accountNumber = accountNumber;
            this.balance = balance;
        }

        public void deposit(int amount) {
            if (amount > 0) {
                balance += amount;
            }
        }

        public void withdraw(int amount) {
            if (amount > 0 && amount <= balance) {
                balance -= amount;
            } else {
                System.out.println("Insufficient funds for withdraw " + amount);
            }
        }

        public int getBalance() {
            return balance;
        }

        public String getAccountNumber() {
            return accountNumber;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int startBalance = Integer.parseInt(sc.nextLine().trim());
        BankAccount account = new BankAccount("ACC-001", startBalance);

        // read operations line by line; an empty line (or end of input) finishes the input
        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) {
                break;
            }
            String[] parts = line.split("\\s+");
            if (parts.length < 2) {
                continue;
            }
            String operation = parts[0];
            int amount = Integer.parseInt(parts[1]);
            if (operation.equalsIgnoreCase("deposit")) {
                account.deposit(amount);
            } else if (operation.equalsIgnoreCase("withdraw")) {
                account.withdraw(amount);
            }
        }

        System.out.println(account.getBalance());
        sc.close();
    }
}