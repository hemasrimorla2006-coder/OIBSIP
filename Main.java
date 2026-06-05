public class Main {
    public static void main(String[] args) {
        // Create account
        // Account(accountNumber, PIN, balance, name)
        Account account = new Account(
            "ACC001", "1234", 50000, "Hemasri Morla");

        // Start ATM
        ATM atm = new ATM(account);
        atm.start();
    }
}
