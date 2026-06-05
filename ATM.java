import java.util.Scanner;

public class ATM {
    private Account currentAccount;
    private TransactionHistory history;
    private Scanner scanner;

    public ATM(Account account) {
        this.currentAccount = account;
        this.history = new TransactionHistory();
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("╔══════════════════════════╗");
        System.out.println("║      WELCOME TO ATM      ║");
        System.out.println("║      by Hemasri Morla    ║");
        System.out.println("╚══════════════════════════╝");

        // PIN Validation
        int pinAttempts = 0;
        boolean pinCorrect = false;

        while (pinAttempts < 3) {
            System.out.print("\nEnter PIN: ");
            String pin = scanner.nextLine();

            if (currentAccount.validatePin(pin)) {
                pinCorrect = true;
                System.out.println("✅ PIN Correct!");
                System.out.println("Welcome, " + 
                    currentAccount.getOwnerName() + "!");
                break;
            } else {
                pinAttempts++;
                System.out.println("❌ Wrong PIN! Attempts left: " 
                    + (3 - pinAttempts));
            }
        }

        if (!pinCorrect) {
            System.out.println("🔒 Card blocked! Too many wrong attempts.");
            return;
        }

        // Main Menu
        showMenu();
    }

    private void showMenu() {
        int choice = 0;

        while (choice != 5) {
            System.out.println("\n╔══════════════════════════╗");
            System.out.println("║        MAIN MENU         ║");
            System.out.println("╠══════════════════════════╣");
            System.out.println("║  1. Transaction History  ║");
            System.out.println("║  2. Withdraw             ║");
            System.out.println("║  3. Deposit              ║");
            System.out.println("║  4. Transfer             ║");
            System.out.println("║  5. Quit                 ║");
            System.out.println("╚══════════════════════════╝");
            System.out.print("Enter choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1: showHistory(); break;
                case 2: withdraw(); break;
                case 3: deposit(); break;
                case 4: transfer(); break;
                case 5: quit(); break;
                default: 
                    System.out.println("❌ Invalid choice!");
            }
        }
    }

    private void showHistory() {
        history.printHistory();
    }

    private void withdraw() {
        System.out.println("\n----- WITHDRAW -----");
        System.out.printf("Current Balance: Rs.%.2f%n", 
            currentAccount.getBalance());
        System.out.print("Enter amount to withdraw: Rs.");
        double amount = scanner.nextDouble();
        scanner.nextLine();

        if (amount <= 0) {
            System.out.println("❌ Invalid amount!");
            return;
        }

        if (currentAccount.withdraw(amount)) {
            System.out.printf("✅ Rs.%.2f withdrawn!%n", amount);
            System.out.printf("New Balance: Rs.%.2f%n", 
                currentAccount.getBalance());
            history.addTransaction(new Transaction(
                "WITHDRAW", amount, currentAccount.getBalance()));
        } else {
            System.out.println("❌ Insufficient balance!");
        }
    }

    private void deposit() {
        System.out.println("\n----- DEPOSIT -----");
        System.out.print("Enter amount to deposit: Rs.");
        double amount = scanner.nextDouble();
        scanner.nextLine();

        if (amount <= 0) {
            System.out.println("❌ Invalid amount!");
            return;
        }

        currentAccount.deposit(amount);
        System.out.printf("✅ Rs.%.2f deposited!%n", amount);
        System.out.printf("New Balance: Rs.%.2f%n", 
            currentAccount.getBalance());
        history.addTransaction(new Transaction(
            "DEPOSIT", amount, currentAccount.getBalance()));
    }

    private void transfer() {
        System.out.println("\n----- TRANSFER -----");
        System.out.printf("Current Balance: Rs.%.2f%n", 
            currentAccount.getBalance());
        System.out.print("Enter amount to transfer: Rs.");
        double amount = scanner.nextDouble();
        scanner.nextLine();

        if (amount <= 0) {
            System.out.println("❌ Invalid amount!");
            return;
        }

        // Create dummy target account for demo
        Account target = new Account(
            "ACC002", "0000", 0, "Target User");

        if (currentAccount.transfer(target, amount)) {
            System.out.printf("✅ Rs.%.2f transferred!%n", amount);
            System.out.printf("New Balance: Rs.%.2f%n", 
                currentAccount.getBalance());
            history.addTransaction(new Transaction(
                "TRANSFER", amount, currentAccount.getBalance()));
        } else {
            System.out.println("❌ Insufficient balance!");
        }
    }

    private void quit() {
        System.out.println("\n╔══════════════════════════╗");
        System.out.println("║  Thank you for using ATM ║");
        System.out.println("║      Have a great day!   ║");
        System.out.println("╚══════════════════════════╝");
    }
}
