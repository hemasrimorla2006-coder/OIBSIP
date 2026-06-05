import java.util.ArrayList;

public class TransactionHistory {
    private ArrayList<Transaction> transactions;

    public TransactionHistory() {
        transactions = new ArrayList<>();
    }

    public void addTransaction(Transaction t) {
        transactions.add(t);
    }

    public void printHistory() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions yet!");
            return;
        }
        System.out.println("\n===== TRANSACTION HISTORY =====");
        for (Transaction t : transactions) {
            System.out.println(t.getDetails());
        }
        System.out.println("================================");
    }
}
    

