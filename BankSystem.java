import java.util.*;

// Transaction class
class Transaction {
    int id;
    String type;
    double amount;

    Transaction(int id, String type, double amount) {
        this.id = id;
        this.type = type;
        this.amount = amount;
    }
}

// Account class using LinkedList (CO2)
class Account {

    int accountNumber;
    String name;
    double balance;

    LinkedList<Transaction> transactions = new LinkedList<>();

    Account(int accountNumber, String name, double balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;
    }

    // Deposit money
    void deposit(double amount) {
        balance += amount;
        transactions.add(new Transaction(transactions.size() + 1, "Deposit", amount));
        System.out.println("Deposit Successful!");
        System.out.println("Current Balance: " + balance);
    }

    // Withdraw money
    void withdraw(double amount) {

        if (balance >= amount) {
            balance -= amount;
            transactions.add(new Transaction(transactions.size() + 1, "Withdraw", amount));
            System.out.println("Withdrawal Successful!");
            System.out.println("Current Balance: " + balance);
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    // Display transactions
    void showTransactions() {

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        System.out.println("\nTransaction History:");
        for (Transaction t : transactions) {
            System.out.println("ID: " + t.id + " | " + t.type + " | Amount: " + t.amount);
        }
    }

    // Binary Search (CO1)
    void searchTransaction(int id) {

        ArrayList<Transaction> list = new ArrayList<>(transactions);

        int low = 0;
        int high = list.size() - 1;

        while (low <= high) {

            int mid = (low + high) / 2;

            if (list.get(mid).id == id) {

                Transaction t = list.get(mid);
                System.out.println("Transaction Found: " + t.type + " Amount: " + t.amount);
                return;
            }

            if (list.get(mid).id < id)
                low = mid + 1;
            else
                high = mid - 1;
        }

        System.out.println("Transaction Not Found.");
    }
}

public class BankSystem {

    // HashMap for account lookup (CO4)
    static HashMap<Integer, Account> accounts = new HashMap<>();

    // Queue for customer service (CO3)
    static Queue<String> customerQueue = new LinkedList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Bank Transaction Management System =====");

            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Show Transactions");
            System.out.println("5. Search Transaction");
            System.out.println("6. Add Customer to Queue");
            System.out.println("7. Serve Customer");
            System.out.println("8. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double bal = sc.nextDouble();

                    accounts.put(accNo, new Account(accNo, name, bal));

                    System.out.println("Account Created Successfully!");
                    break;

                case 2:

                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextInt();

                    if (accounts.containsKey(accNo)) {

                        System.out.print("Enter Deposit Amount: ");
                        double amt = sc.nextDouble();

                        accounts.get(accNo).deposit(amt);
                    } else {
                        System.out.println("Account Not Found.");
                    }

                    break;

                case 3:

                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextInt();

                    if (accounts.containsKey(accNo)) {

                        System.out.print("Enter Withdraw Amount: ");
                        double amt = sc.nextDouble();

                        accounts.get(accNo).withdraw(amt);
                    } else {
                        System.out.println("Account Not Found.");
                    }

                    break;

                case 4:

                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextInt();

                    if (accounts.containsKey(accNo)) {
                        accounts.get(accNo).showTransactions();
                    } else {
                        System.out.println("Account Not Found.");
                    }

                    break;

                case 5:

                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextInt();

                    if (accounts.containsKey(accNo)) {

                        System.out.print("Enter Transaction ID: ");
                        int id = sc.nextInt();

                        accounts.get(accNo).searchTransaction(id);
                    } else {
                        System.out.println("Account Not Found.");
                    }

                    break;

                case 6:

                    sc.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String customer = sc.nextLine();

                    customerQueue.add(customer);

                    System.out.println("Customer Added to Queue.");
                    break;

                case 7:

                    if (!customerQueue.isEmpty()) {
                        System.out.println("Serving Customer: " + customerQueue.poll());
                    } else {
                        System.out.println("No Customers in Queue.");
                    }
                    
                    break;

                case 8:

                    System.out.println("Thank You!");
                    System.exit(0);
                    break;

                default:

                    System.out.println("Invalid Choice.");
            }
        }
    }
}