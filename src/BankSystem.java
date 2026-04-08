import java.util.*;

public class BankSystem {

    static LinkedList<BankAccount> accounts = new LinkedList<>();
    static MyStack history = new MyStack();
    static Queue<String> billQueue = new LinkedList<>();
    static Queue<BankAccount> accountRequests = new LinkedList<>();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1 – Enter Bank");
            System.out.println("2 – Enter ATM");
            System.out.println("3 – Admin Area");
            System.out.println("4 – Show Array Accounts");
            System.out.println("5 – Exit");

            int choice;

            try {
                choice = sc.nextInt();
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine();
                continue;
            }

            switch (choice) {
                case 1 -> bankMenu();
                case 2 -> atmMenu();
                case 3 -> adminMenu();
                case 4 -> showArrayAccounts();
                case 5 -> System.exit(0);
                default -> System.out.println("Invalid menu option");
            }
        }
    }

    static void bankMenu() {
        System.out.println("\n1 Add Account");
        System.out.println("2 Display Accounts");
        System.out.println("3 Deposit");
        System.out.println("4 Withdraw");
        System.out.println("5 Request Account");
        System.out.println("6 Add Bill");
        System.out.println("7 Search Account");

        int c;

        try {
            c = sc.nextInt();
        } catch (Exception e) {
            System.out.println("Invalid input!");
            sc.nextLine();
            return;
        }

        switch (c) {
            case 1 -> addAccount();
            case 2 -> displayAccounts();
            case 3 -> deposit();
            case 4 -> withdraw();
            case 5 -> requestAccount();
            case 6 -> addBill();
            case 7 -> searchAccount();
            default -> System.out.println("Invalid menu option");
        }
    }
    static void addAccount() {
        int accNum;
        String name;
        double balance;

        try {
            System.out.print("Enter account number: ");
            accNum = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter username: ");
            name = sc.nextLine();

            System.out.print("Enter balance: ");
            balance = sc.nextDouble();
        } catch (Exception e) {
            System.out.println("Invalid input!");
            sc.nextLine();
            return;
        }

        accounts.add(new BankAccount(accNum, name, balance));
        System.out.println("Account added successfully");
    }

    static void displayAccounts() {
        for (BankAccount acc : accounts) {
            acc.display();
        }
    }
    static BankAccount findAccount(String username) {
        for (BankAccount acc : accounts) {
            if (acc.username.equalsIgnoreCase(username)) {
                return acc;
            }
        }
        return null;
    }
    static void deposit() {
        sc.nextLine();
        System.out.print("Enter username: ");
        String name = sc.nextLine();
        BankAccount acc = findAccount(name);
        if (acc != null) {
            double amount;
            System.out.print("Deposit amount: ");
            try {
                amount = sc.nextDouble();
            } catch (Exception e) {
                System.out.println("Invalid amount!");
                sc.nextLine();
                return;
            }
            acc.balance += amount;
            history.push("Deposit " + amount + " to " + name);

            System.out.println("New balance: " + acc.balance);
        } else {
            System.out.println("Account not found");
        }
    }

    static void withdraw() {
        sc.nextLine();
        System.out.print("Enter username: ");
        String name = sc.nextLine();

        BankAccount acc = findAccount(name);

        if (acc != null) {
            double amount;

            System.out.print("Withdraw amount: ");
            try {
                amount = sc.nextDouble();
            } catch (Exception e) {
                System.out.println("Invalid amount!");
                sc.nextLine();
                return;
            }

            if (acc.balance >= amount) {
                acc.balance -= amount;
                history.push("Withdraw " + amount + " from " + name);
                System.out.println("New balance: " + acc.balance);
            } else {
                System.out.println("Insufficient balance");
            }
        } else {
            System.out.println("Account not found");
        }
    }
    static void requestAccount() {
        sc.nextLine();
        System.out.print("Enter username: ");
        String name = sc.nextLine();
        accountRequests.add(new BankAccount(0, name, 0));
        System.out.println("Request submitted");
    }
    static void addBill() {
        sc.nextLine();
        System.out.print("Enter bill name: ");
        String bill = sc.nextLine();

        billQueue.add(bill);
        System.out.println("Added: " + bill);
    }
    static void searchAccount() {
        sc.nextLine();
        System.out.print("Enter username: ");
        String name = sc.nextLine();

        BankAccount acc = findAccount(name);

        if (acc != null) acc.display();
        else System.out.println("Not found");
    }
    static void atmMenu() {
        System.out.println("\n1 Balance enquiry");
        System.out.println("2 Withdraw");
        System.out.println("3 Last transaction");
        System.out.println("4 Undo transaction");
        System.out.println("5 Show history");

        int c;

        try {
            c = sc.nextInt();
        } catch (Exception e) {
            System.out.println("Invalid input!");
            sc.nextLine();
            return;
        }

        switch (c) {
            case 1 -> {
                sc.nextLine();
                System.out.print("Enter username: ");
                String name = sc.nextLine();
                BankAccount acc = findAccount(name);
                if (acc != null) System.out.println(acc.balance);
                else System.out.println("Account not found");
            }
            case 2 -> withdraw();
            case 3 -> System.out.println(history.peek());
            case 4 -> System.out.println("Undo → " + history.pop());
            case 5 -> history.display();
            default -> System.out.println("Invalid menu option");
        }
    }

    static void adminMenu() {
        System.out.println("\n1 Process Account Requests");
        System.out.println("2 Show Requests");
        System.out.println("3 Process Bills");
        System.out.println("4 Show Bills");

        int c;
        try {
            c = sc.nextInt();
        } catch (Exception e) {
            System.out.println("Invalid input!");
            sc.nextLine();
            return;
        }
        switch (c) {
            case 1 -> processRequest();
            case 2 -> System.out.println(accountRequests.size());
            case 3 -> processBill();
            case 4 -> System.out.println(billQueue);
            default -> System.out.println("Invalid menu option");
        }
    }
    static void processRequest() {
        if (!accountRequests.isEmpty()) {
            BankAccount acc = accountRequests.poll();
            acc.accountNumber = new Random().nextInt(1000);
            accounts.add(acc);
            System.out.println("Account created for " + acc.username);
        }
    }

    static void processBill() {
        if (!billQueue.isEmpty()) {
            System.out.println("Processing: " + billQueue.poll());
        }
    }

    static void showArrayAccounts() {
        BankAccount[] arr = {
                new BankAccount(1, "Ali", 100000),
                new BankAccount(2, "Sara", 200000),
                new BankAccount(3, "John", 150000)
        };

        for (BankAccount acc : arr) {
            acc.display();
        }
    }
}