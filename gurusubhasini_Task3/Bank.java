import java.util.HashMap;

public class Bank {
    private HashMap<String, Account> users = new HashMap<>();

    public Bank() {
        users.put("suha01", new Account("suha01", "1234", 5000));
        users.put("rahul02", new Account("rahul02", "5678", 3000));
    }

    public Account findUser(String id) {
        return users.get(id);
    }
}