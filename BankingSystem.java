import java.util.*;

class Account {
    String username;
    String password;
    double balance;

    Account(String username, String password, double balance) {
        this.username = username;
        this.password = password;
        this.balance = balance;
    }
}

public class BankingSystem {
    static Scanner sc = new Scanner(System.in);
    static Map<String, Account> accounts = new HashMap<>();
    static Account currentAccount = null;

    public static void main(String[] args) {
        while (true) {
            if (currentAccount == null) {
                System.out.println("1. Signup\n2. Sign in\n3. Exit");
                int choice = sc.nextInt();
                sc.nextLine(); // consume newline
                switch (choice) {
                    case 1: signup(); break;
                    case 2: signin(); break;
                    case 3: System.exit(0);
                }
            } else {
                System.out.println("\n1. View balance\n2. Deposit\n3. Withdraw\n4. Transfer\n5. Close account\n6. Sign out");
                int choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1: viewBalance(); break;
                    case 2: deposit(); break;
                    case 3: withdraw(); break;
                    case 4: transfer(); break;
                    case 5: closeAccount(); break;
                    case 6: currentAccount = null; break;
                }
            }
        }
    }

    static void signup() {
        System.out.print("Enter new username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();
        accounts.put(username, new Account(username, password, 0.0));
        System.out.println("Account created. Please sign in next.");
    }

    static void signin() {
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();
        Account acc = accounts.get(username);
        if (acc != null && acc.password.equals(password)) {
            currentAccount = acc;
            System.out.println("Signed in!");
        } else {
            System.out.println("Invalid username or password.");
        }
    }

    static void viewBalance() {
        System.out.println("Balance: " + currentAccount.balance);
    }

    static void deposit() {
        System.out.print("Deposit amount: ");
        double amt = sc.nextDouble();
        currentAccount.balance += amt;
        System.out.println("Deposit successful.");
    }

    static void withdraw() {
        System.out.print("Withdraw amount: ");
        double amt = sc.nextDouble();
        if (amt <= currentAccount.balance) {
            currentAccount.balance -= amt;
            System.out.println("Withdrawal successful.");
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    static void transfer() {
        System.out.print("Transfer to username: ");
        String target = sc.nextLine();
        System.out.print("Amount: ");
        double amt = sc.nextDouble();
        sc.nextLine();
        if (accounts.containsKey(target) && amt <= currentAccount.balance) {
            currentAccount.balance -= amt;
            accounts.get(target).balance += amt;
            System.out.println("Transfer successful.");
        } else {
            System.out.println("Transfer failed.");
        }
    }

    static void closeAccount() {
        accounts.remove(currentAccount.username);
        currentAccount = null;
        System.out.println("Account closed.");
    }
}
