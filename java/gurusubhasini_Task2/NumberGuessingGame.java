import java.util.*;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rd = new Random();
        int roundNo = 1;
        ArrayList<String> resultList = new ArrayList<>();

        System.out.println("=== Welcome to Guess The Number ===");

        while (true) {
            System.out.println("\nChoose Level:");
            System.out.println("1. Easy (1-50, 10 chances)");
            System.out.println("2. Medium (1-100, 7 chances)");
            System.out.println("3. Hard (1-200, 5 chances)");

            int choice;
            while (true) {
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                if (choice >= 1 && choice <= 3)
                    break;
                System.out.println("Invalid choice! Please enter 1, 2 or 3 only.");
            }

            int maxNum = 100, maxTry = 7;
            if (choice == 1) {
                maxNum = 50;
                maxTry = 10;
            } else if (choice == 3) {
                maxNum = 200;
                maxTry = 5;
            }

            int secret = rd.nextInt(maxNum) + 1;
            int used = 0;
            boolean win = false;

            System.out.println("\nRound " + roundNo + " started! Guess between 1 and " + maxNum);

            while (used < maxTry) {
                System.out.print("Attempt " + (used + 1) + "/" + maxTry + " - Your guess: ");
                int guess = sc.nextInt();

                if (guess < 1 || guess > maxNum) {
                    System.out.println("Please guess between 1 and " + maxNum + " only.");
                    continue;
                }

                used++;

                if (guess == secret) {
                    System.out.println("Correct! You found it.");
                    win = true;
                    break;
                } else if (guess > secret) {
                    System.out.println("Too High!");
                } else {
                    System.out.println("Too Low!");
                }
            }

            if (!win) {
                System.out.println("You Lost! The number was " + secret);
                resultList.add("Round " + roundNo + " - Failed");
            } else {
                resultList.add("Round " + roundNo + " - guessed in " + used + " attempts");
            }

            System.out.println("\n--- Score Summary ---");
            for (String s : resultList)
                System.out.println(s);

            System.out.print("\nPlay Again? (yes/no): ");
            String again = sc.next();
            if (!again.equalsIgnoreCase("yes"))
                break;
            roundNo++;
        }
        System.out.println("Thanks for playing!");
        sc.close();
    }
}
