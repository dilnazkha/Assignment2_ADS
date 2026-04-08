import java.util.*;
class BankAccount {
    int accountNumber;
    String username;
    double balance;

    public BankAccount(int accountNumber, String username, double balance) {
        this.accountNumber = accountNumber;
        this.username = username;
        this.balance = balance;
    }

    public void display() {
        System.out.println(username + " – Balance: " + balance);
    }
}


class MyStack {
    String[] data = new String[100];
    int top = -1;

    void push(String value) {
        if (top < data.length - 1) {
            top++;
            data[top] = value;
        } else {
            System.out.println("Stack overflow");
        }
    }
    void display() {
        if (top == -1) {
            System.out.println("No transactions");
            return;
        }

        System.out.println("Transaction History:");

        for (int i = top; i >= 0; i--) {
            System.out.println(data[i]);
        }
    }

    String pop() {
        if (top >= 0) {
            return data[top--];
        }
        return "Stack is empty";
    }

    String peek() {
        if (top >= 0) {
            return data[top];
        }
        return "Stack is empty";
    }
}


public class BankSystem {

    static LinkedList<BankAccount> accounts = new LinkedList<>();
    static MyStack history = new MyStack();
    static Queue<String> billQueue = new LinkedList<>();
    static Queue<BankAccount> accountRequests = new LinkedList<>();

    static Scanner sc = new Scanner(System.in);
    static void searchAccount() {
        sc.nextLine();
        System.out.print("Enter username to search: ");
        String name = sc.nextLine();

        BankAccount acc = findAccount(name);

        if (acc != null) {
            System.out.println("Account found:");
            acc.display();
        } else {
            System.out.println("Account not found");
        }
    }

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n1 – Enter Bank");
            System.out.println("2 – Enter ATM");
            System.out.println("3 – Admin Area");
            System.out.println("4 – Show Array Accounts");
            System.out.println("5 – Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> bankMenu();
                case 2 -> atmMenu();
                case 3 -> adminMenu();
                case 4 -> showArrayAccounts();
                case 5 -> System.exit(0);
            }
        }
    }


    static void addAccount() {
        System.out.print("Enter account number: ");
        int accNum = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter username: ");
        String name = sc.nextLine();

        System.out.print("Enter balance: ");
        double balance = sc.nextDouble();

        accounts.add(new BankAccount(accNum, name, balance));
        System.out.println("Account added successfully");
    }

    static void displayAccounts() {
        System.out.println("\nAccounts List:");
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
            System.out.print("Deposit amount: ");
            double amount = sc.nextDouble();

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
            System.out.print("Withdraw amount: ");
            double amount = sc.nextDouble();

            if (acc.balance >= amount) {
                acc.balance -= amount;
                history.push("Withdraw " + amount + " from " + name);

                System.out.println("New balance: " + acc.balance);
            } else {
                System.out.println("Not enough balance!");
            }
        } else {
            System.out.println("Account not found");
        }
    }


    static void showLastTransaction() {
        System.out.println("Last transaction: " + history.peek());
    }

    static void undoTransaction() {
        System.out.println("Undo → " + history.pop());
    }


    static void addBill() {
        sc.nextLine();
        System.out.print("Enter bill name: ");
        String bill = sc.nextLine();

        billQueue.add(bill);
        System.out.println("Added: " + bill);
    }

    static void processBill() {
        if (!billQueue.isEmpty()) {
            System.out.println("Processing: " + billQueue.poll());
        } else {
            System.out.println("No bills in queue");
        }
    }

    static void showBills() {
        System.out.println("Remaining bills: " + billQueue);
    }


    static void requestAccount() {
        sc.nextLine();
        System.out.print("Enter username: ");
        String name = sc.nextLine();

        accountRequests.add(new BankAccount(0, name, 0));
        System.out.println("Request submitted");
    }

    static void processRequest() {
        if (!accountRequests.isEmpty()) {
            BankAccount acc = accountRequests.poll();
            acc.accountNumber = new Random().nextInt(1000);

            accounts.add(acc);
            System.out.println("Account created for " + acc.username);
        } else {
            System.out.println("No requests");
        }
    }

    static void showRequests() {
        System.out.println("Pending requests: " + accountRequests.size());
    }


    static void showArrayAccounts() {
        BankAccount[] arr = {
                new BankAccount(1, "Ali", 100000),
                new BankAccount(2, "Altynbek", 200000),
                new BankAccount(3, "Altyn", 150000)
        };

        System.out.println("\nArray Accounts:");
        for (BankAccount acc : arr) {
            acc.display();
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
        System.out.println("8 Back");

        int c = sc.nextInt();

        switch (c) {
            case 1 -> addAccount();
            case 2 -> displayAccounts();
            case 3 -> deposit();
            case 4 -> withdraw();
            case 5 -> requestAccount();
            case 6 -> addBill();
            case 7 -> searchAccount();
        }
    }

    static void atmMenu() {
        System.out.println("\n1 Balance enquiry");
        System.out.println("2 Withdraw");
        System.out.println("3 Last transaction");
        System.out.println("4 Undo transaction");
        System.out.println("5 Show full transaction history");

        int c = sc.nextInt();

        switch (c) {
            case 1 -> {
                sc.nextLine();
                System.out.print("Enter username: ");
                String name = sc.nextLine();

                BankAccount acc = findAccount(name);
                if (acc != null)
                    System.out.println("Balance: " + acc.balance);
            }
            case 2 -> withdraw();
            case 3 -> showLastTransaction();
            case 4 -> undoTransaction();
            case 5 -> history.display();
        }
    }

    static void adminMenu() {
        System.out.println("\n1 Process Account Requests");
        System.out.println("2 Show Requests");
        System.out.println("3 Process Bills");
        System.out.println("4 Show Bills");

        int c = sc.nextInt();

        switch (c) {
            case 1 -> processRequest();
            case 2 -> showRequests();
            case 3 -> processBill();
            case 4 -> showBills();
        }
    }
}