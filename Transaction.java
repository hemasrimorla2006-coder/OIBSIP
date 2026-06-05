import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private String type;
    private double amount;
    private String dateTime;
    private double balanceAfter;

    public Transaction(String type, double amount, 
                      double balanceAfter) {
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        DateTimeFormatter formatter = DateTimeFormatter
            .ofPattern("dd-MM-yyyy HH:mm:ss");
        this.dateTime = LocalDateTime.now().format(formatter);
    }

    public String getDetails() {
        return "| " + type + 
               " | Amount: Rs." + amount + 
               " | Balance: Rs." + balanceAfter + 
               " | " + dateTime + " |";
    }
}
