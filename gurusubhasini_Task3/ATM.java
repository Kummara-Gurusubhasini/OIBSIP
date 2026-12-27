import java.util.Scanner;

public class ATM {
    private Bank bank = new Bank();
    private Scanner sc = new Scanner(System.in);

    public void start() {
        Account current = null;
        int tries = 0;
        System.out.println("=== Welcome to ATM ===");

        while (tries < 3 && current == null) {
            System.out.print("Enter User ID: ");
            String id = sc.next();
            System.out.print("Enter PIN: ");
            String pin = sc.next();

            Account acc = bank.findUser(id);
            if (acc != null && acc.getPin().equals(pin)) {
                current = acc;
                System.out.println("Login Successful!");
            } else {
                tries++;
                System.out.println("Wrong ID or PIN. Attempts left: " + (3 - tries));
            }
        }

        if (current == null) {
            System.out.println("Access Denied! Card Blocked.");
            return;
        }

        while (true) {
            System.out.println("\nCurrent Balance: Rs." + current.getBalance());
            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Quit");
            System.out.print("Select option: ");
            int opt = sc.nextInt();

            switch (opt) {
                case 1:
                    System.out.println("\n--- Transaction History ---");
                    if (current.getHistory().isEmpty())
                        System.out.println("No transactions yet.");
                    else
                        for (Transaction t : current.getHistory())
                            System.out.println(t.getDetails());
                    break;
                case 2:
                    System.out.print("Enter withdraw amount: ");
                    double w = sc.nextDouble();
                    if (w <= 0) System.out.println("Invalid amount.");
                    else if (w > current.getBalance()) System.out.println("Insufficient Funds");
                    else {
                        current.cutMoney(w);
                        current.addHistory("Withdrawn: Rs." + w);
                        System.out.println("Please collect your cash.");
                    }
                    break;
                case 3:
                    System.out.print("Enter deposit amount: ");
                    double d = sc.nextDouble();
                    if (d <= 0) System.out.println("Invalid amount.");
                    else {
                        current.addMoney(d);
                        current.addHistory("Deposited: Rs." + d);
                        System.out.println("Deposit successful.");
                    }
                    break;
                case 4:
                    System.out.print("Enter receiver User ID: ");
                    String rid = sc.next();
                    System.out.print("Enter transfer amount: ");
                    double amt = sc.nextDouble();
                    Account receiver = bank.findUser(rid);
                    if (receiver == null) System.out.println("Receiver not found.");
                    else if (rid.equals(current.getUserId())) System.out.println("You cannot transfer to yourself.");
                    else if (amt <= 0) System.out.println("Invalid amount.");
                    else if (amt > current.getBalance()) System.out.println("Insufficient Funds");
                    else {
                        current.cutMoney(amt);
                        receiver.addMoney(amt);
                        current.addHistory("Transferred Rs." + amt + " to " + rid);
                        receiver.addHistory("Received Rs." + amt + " from " + current.getUserId());
                        System.out.println("Transfer successful.");
                    }
                    break;
                case 5:
                    System.out.println("Thank you! Visit again.");
                    return;
                default:
                    System.out.println("Invalid option. Enter 1 to 5 only.");
            }
        }
    }
}