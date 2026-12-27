import java.util.ArrayList;

public class Account {
    private String userId;
    private String pin;
    private double balance;
    private ArrayList<Transaction> history = new ArrayList<>();

    public Account(String userId, String pin, double balance) {
        this.userId = userId;
        this.pin = pin;
        this.balance = balance;
    }

    public String getUserId() { return userId; }
    public String getPin() { return pin; }
    public double getBalance() { return balance; }
    public ArrayList<Transaction> getHistory() { return history; }

    public void addMoney(double amt) { balance += amt; }
    public void cutMoney(double amt) { balance -= amt; }
    public void addHistory(String msg) { history.add(new Transaction(msg)); }
}