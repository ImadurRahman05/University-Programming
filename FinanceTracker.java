
import java.util.Scanner;

public class FinanceTracker
{

    // Arrays to store transaction information
    static String[] descriptions = new String[100];
    static double[] amounts = new double[100];
    static String[] types = new String[100];

    // Keeps track of how many transactions have been added
    static int transactionCount = 0;

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) 
    {

        int choice = 0;

        System.out.println("Welcome to Imad Finance Tracker!");

        // Keep showing the menu until the user exits
        while (choice != 5) {

            displayMenu();

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    addIncome();
                    break;

                case 2:
                    addExpense();
                    break;

                case 3:
                    viewTransactions();
                    break;

                case 4:
                    viewSummary();
                    break;

                case 5:
                    System.out.println("Thank you for using Imad Finance!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }

    // Displays the main menu
    public static void displayMenu() 
    {

        System.out.println("\n===== IMAD FINANCE =====");
        System.out.println("1. Add Income");
        System.out.println("2. Add Expense");
        System.out.println("3. View Transactions");
        System.out.println("4. View Financial Summary");
        System.out.println("5. Exit");
    }

    // Allows the user to add income
    public static void addIncome() {

        if (transactionCount < 100) {

            System.out.print("Enter income description: ");
            String description = scanner.nextLine();

            System.out.print("Enter income amount: £");
            double amount = scanner.nextDouble();
            scanner.nextLine();

            descriptions[transactionCount] = description;
            amounts[transactionCount] = amount;
            types[transactionCount] = "Income";

            transactionCount++;

            System.out.println("Income added successfully!");

        } else {
            System.out.println("Transaction list is full.");
        }
    }

    // Allows the user to add an expense
    public static void addExpense() {

        if (transactionCount < 100) {

            System.out.print("Enter expense description: ");
            String description = scanner.nextLine();

            System.out.print("Enter expense amount: £");
            double amount = scanner.nextDouble();
            scanner.nextLine();

            descriptions[transactionCount] = description;
            amounts[transactionCount] = amount;
            types[transactionCount] = "Expense";

            transactionCount++;

            System.out.println("Expense added successfully!");

        } else {
            System.out.println("Transaction list is full.");
        }
    }

    // Displays all transactions
    public static void viewTransactions() {

        System.out.println("\n===== TRANSACTIONS =====");

        if (transactionCount == 0) {

            System.out.println("No transactions recorded.");

        } else {

            for (int i = 0; i < transactionCount; i++) 
            {
                System.out.println(
                    (i + 1) + ". " +
                    types[i] + " - " +
                    descriptions[i] + ": £" +
                    amounts[i]
                );
            }
        }
    }

    // Calculates total income and expenses
    public static void viewSummary() 
    {

        double totalIncome = 0;
        double totalExpenses = 0;

        for (int i = 0; i < transactionCount; i++) {

            if (types[i].equals("Income")) 
            {
                totalIncome = totalIncome + amounts[i];

            } else if (types[i].equals("Expense")) 
            {
                totalExpenses = totalExpenses + amounts[i];
            }
        }

        double balance = totalIncome - totalExpenses;

        System.out.println("\n===== FINANCIAL SUMMARY =====");
        System.out.println("Total Income: £" + totalIncome);
        System.out.println("Total Expenses: £" + totalExpenses);
        System.out.println("Remaining Balance: £" + balance);
    }

// Keeps asking until the user enters a whole number, then returns it.
// hasNextInt() checks the input BEFORE reading it, so bad input never
// reaches nextInt() and the program can't crash.
public static int readInt(String prompt) {
    System.out.print(prompt);

    while (!scanner.hasNextInt()) {
        scanner.nextLine(); // throw away the invalid input
        System.out.println("Invalid input - please enter a whole number.");
        System.out.print(prompt);
    }

    int value = scanner.nextInt();
    scanner.nextLine(); // clear the leftover newline
    return value;
}

// Keeps asking until the user enters a number greater than 0.
// Negative or zero amounts make no sense for income or expenses.
public static double readPositiveAmount(String prompt) {
    double amount = 0;

    while (amount <= 0) {
        System.out.print(prompt);

        if (scanner.hasNextDouble()) {
            amount = scanner.nextDouble();
            scanner.nextLine();

            if (amount <= 0) {
                System.out.println("Amount must be greater than 0.");
            }
        } else {
            scanner.nextLine(); // throw away the invalid input
            System.out.println("Invalid input - please enter a number, e.g. 12.50");
        }
    }

    return amount;
}


}
