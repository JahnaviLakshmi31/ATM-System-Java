import java.util.*;

class Transaction {
    char type; // W = Withdraw, D = Deposit, T = Transfer
    double amount;

    Transaction(char type, double amount) {
        this.type = type;
        this.amount = amount;
    }
}

public class ATMSystem {

    static double accountBalance = 1000.0;
    static ArrayList<Transaction> transactionHistory = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    // PIN Verification
    static boolean verifyPIN() {
        System.out.print("Enter your PIN: ");
        int enteredPIN = sc.nextInt();
        int correctPIN = 1234;

        if (enteredPIN == correctPIN) {
            System.out.println("PIN verification successful.\n");
            return true;
        } else {
            System.out.println("Incorrect PIN. Exiting...");
            return false;
        }
    }

    static void displayMenu() {
        System.out.println("\n******** Welcome to ATM Service ********");
        System.out.println("1. Balance Inquiry");
        System.out.println("2. Cash Withdrawal");
        System.out.println("3. Cash Deposit");
        System.out.println("4. Fund Transfer");
        System.out.println("5. Transaction History");
        System.out.println("6. Exit");
        System.out.println("========================================");
    }

    static void balanceInquiry() {
        System.out.println("Your account balance: $" + accountBalance);
    }

    static void cashWithdrawal() {
        System.out.print("Enter withdrawal amount: $");
        double amount = sc.nextDouble();

        if (amount > 0 && amount <= accountBalance) {
            accountBalance -= amount;
            transactionHistory.add(new Transaction('W', amount));
            System.out.println("Withdrawal successful.");
        } else {
            System.out.println("Invalid amount or insufficient funds.");
        }
    }

    static void cashDeposit() {
        System.out.print("Enter deposit amount: $");
        double amount = sc.nextDouble();

        if (amount > 0) {
            accountBalance += amount;
            transactionHistory.add(new Transaction('D', amount));
            System.out.println("Deposit successful.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    static void fundTransfer() {
        System.out.print("Enter recipient account number: ");
        int recipient = sc.nextInt();

        System.out.print("Enter transfer amount: $");
        double amount = sc.nextDouble();

        if (amount > 0 && amount <= accountBalance) {
            accountBalance -= amount;
            transactionHistory.add(new Transaction('T', amount));
            System.out.println("Transferred $" + amount + " to account " + recipient);
        } else {
            System.out.println("Invalid amount or insufficient funds.");
        }
    }

    static void showTransactionHistory() {
        System.out.println("\n===== Transaction History =====");

        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            for (int i = 0; i < transactionHistory.size(); i++) {
                Transaction t = transactionHistory.get(i);

                System.out.print((i + 1) + ". ");

                switch (t.type) {
                    case 'W':
                        System.out.println("Withdrawal: $" + t.amount);
                        break;
                    case 'D':
                        System.out.println("Deposit: $" + t.amount);
                        break;
                    case 'T':
                        System.out.println("Transfer: $" + t.amount);
                        break;
                }
            }
        }

        System.out.println("================================");
    }

    public static void main(String[] args) {

        if (!verifyPIN()) {
            return;
        }

        int option;

        do {
            displayMenu();
            System.out.print("Enter your choice: ");
            option = sc.nextInt();

            switch (option) {
                case 1:
                    balanceInquiry();
                    break;
                case 2:
                    cashWithdrawal();
                    break;
                case 3:
                    cashDeposit();
                    break;
                case 4:
                    fundTransfer();
                    break;
                case 5:
                    showTransactionHistory();
                    break;
                case 6:
                    System.out.println("THANK YOU FOR USING ATM SERVICE");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }

        } while (option != 6);
    }
}