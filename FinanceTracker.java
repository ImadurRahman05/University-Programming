
import java.util.Scanner;

public class FinanceTracker
{

    // Array to store Transaction objects
    static Transaction[] transactions = new Transaction[100];

    // Keeps track of how many transactions have been added
    static int transactionCount = 0;

    // Stores the user's spending budget
    static double spendingBudget = 0;
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) 
    {

        int choice = 0;

        System.out.println("Welcome to Imad Finance Tracker!");

        // Keep showing the menu until the user exits
        while (choice != 8) 
        {

            displayMenu();

            choice = readInt("Enter your choice: ");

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
                    setBudget();
                    break;

                case 6:
                    calculateZakat();
                    break;

                case 7:
                    viewSadaqah();
                    break;

                case 8:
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
        System.out.println("5. Set spending budget");
        System.out.println("6. Calculate Zakat");
        System.out.println("7. Sadaqah Tracker");
        System.out.println("8. Exit");
    }

    // Allows the user to add income
    public static void addIncome() {

        if (transactionCount < 100) {

            String description = readDescription("Enter income description: ");

            double amount = readPositiveAmount("Enter income amount: £");

            transactions[transactionCount] =
            new Transaction(description, amount, "Income", "Income");

            transactionCount++;

            System.out.println("Income added successfully!");

        } else {
            System.out.println("Transaction list is full.");
        }
    }

    // Allows the user to add an expense
    public static void addExpense() {

        if (transactionCount < 100) {

            String description = readDescription("Enter expense description: ");

            double amount = readPositiveAmount("Enter expense amount: £");

            // Ask the user to select a category
            String category = chooseCategory();

            transactions[transactionCount] =
            new Transaction(description, amount, "Expense", category);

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
                Transaction transaction = transactions[i];

                System.out.println(
                (i + 1) + ". " +
                 transaction.getType() + " - " +
                 transaction.getDescription() + ": £" +
                 transaction.getAmount() + " (" +
                 transaction.getCategory() + ")"

                );
            }
        }
    }

   
    // Calculates income, expenses and spending by category
    public static void viewSummary()
    {
        double totalIncome = 0;
        double totalExpenses = 0;

        double foodTotal = 0;
        double billsTotal = 0;
        double transportTotal = 0;
        double shoppingTotal = 0;
        double charityTotal = 0;
        double otherTotal = 0;

        // Loop through all the transactions the user made
        for (int i = 0; i < transactionCount; i++)
        {
            Transaction transaction = transactions[i];

            if (transaction.getType().equals("Income"))
            {
                totalIncome = totalIncome + transaction.getAmount();
            }
            else if (transaction.getType().equals("Expense"))
            {
                totalExpenses = totalExpenses + transaction.getAmount();

                // Check the expense category
                if (transaction.getCategory().equals("Food"))
                {
                    foodTotal = foodTotal + transaction.getAmount();
                }
                else if (transaction.getCategory().equals("Bills"))
                {
                    billsTotal = billsTotal + transaction.getAmount();
                }
                else if (transaction.getCategory().equals("Transport"))
                {
                    transportTotal = transportTotal + transaction.getAmount();
                }
                else if (transaction.getCategory().equals("Shopping"))
                {
                    shoppingTotal = shoppingTotal + transaction.getAmount();
                }
                else if (transaction.getCategory().equals("Charity"))
                {
                    charityTotal = charityTotal + transaction.getAmount();
                }
                else
                {
                    otherTotal = otherTotal + transaction.getAmount();
                }
            }
        }

        double balance = totalIncome - totalExpenses;

        System.out.println("\n===== FINANCIAL SUMMARY =====");
        System.out.println("Total Income: £" + totalIncome);
        System.out.println("Total Expenses: £" + totalExpenses);
        System.out.println("Remaining Balance: £" + balance);

        System.out.println("\n----- EXPENSE BREAKDOWN -----");
        System.out.println("Food: £" + foodTotal);
        System.out.println("Bills: £" + billsTotal);
        System.out.println("Transport: £" + transportTotal);
        System.out.println("Shopping: £" + shoppingTotal);
        System.out.println("Charity / Donations: £" + charityTotal);
        System.out.println("Other: £" + otherTotal);


        // Display the user's budget information
        System.out.println("\n----- SPENDING BUDGET -----");

        if (spendingBudget == 0)
        {
            System.out.println("No spending budget has been set.");
        }
        else
        {
            double remainingBudget = spendingBudget - totalExpenses;

            System.out.println("Budget: £" + spendingBudget);
            System.out.println("Total Spent: £" + totalExpenses);

            if (remainingBudget >= 0)
            {
                System.out.println("Remaining Budget: £" + remainingBudget);
                System.out.println("You are within your budget!");
            }
            else
            {
                System.out.println("Warning! You have exceeded your budget by £"
                    + (totalExpenses - spendingBudget));
            }
        }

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


    // Reads an amount that can be zero or greater
    public static double readNonNegativeAmount(String prompt)
    {
        double amount = -1;

        while (amount < 0)
        {
            System.out.print(prompt);

            if (scanner.hasNextDouble())
            {
                amount = scanner.nextDouble();
                scanner.nextLine();

                if (!Double.isFinite(amount) || amount < 0)
                {
                    System.out.println("Please enter zero or a positive amount.");
                    amount = -1;
                }
            }
            else
            {
                scanner.nextLine();
                System.out.println("Invalid input. Please enter a number.");
            }
        }

        return amount;
    }


    // Keeps asking until the user enters a description
    public static String readDescription(String prompt)
    {
        String description = "";

        while (description.equals(""))
        {
            System.out.print(prompt);
            description = scanner.nextLine().trim();

            if (description.equals(""))
            {
                System.out.println("Description cannot be empty.");
            }
        }

        return description;
    }


    // Allows the user to choose an expense category
    public static String chooseCategory()
    {
        String category = "";

        while (category.equals(""))
        {
            System.out.println("\n===== EXPENSE CATEGORIES =====");
            System.out.println("1. Food");
            System.out.println("2. Bills");
            System.out.println("3. Transport");
            System.out.println("4. Shopping");
            System.out.println("5. Charity");
            System.out.println("6. Other");

            int choice = readInt("Enter category: ");

            switch (choice)
            {
                case 1:
                    category = "Food";
                    break;

                case 2:
                    category = "Bills";
                    break;

                case 3:
                    category = "Transport";
                    break;

                case 4:
                    category = "Shopping";
                    break;

                case 5:
                    category = "Charity";
                    break;

                case 6:
                    category = "Other";
                    break;

                default:
                    System.out.println("Invalid category. Try again.");
            }
        }

        return category;
    }


    // Allows the user to set or change their spending budget
    public static void setBudget()
    {
        System.out.println("\n===== SET SPENDING BUDGET =====");

        spendingBudget = readPositiveAmount("Enter your budget: £");

        System.out.println("Budget set successfully!");
        System.out.println("Your budget is £" + spendingBudget);
    }


    // Calculates an estimated Zakat payment
    public static void calculateZakat()
    {
        System.out.println("\n===== ZAKAT CALCULATOR =====");

        // Ask the user for their assets
        double cash = readNonNegativeAmount("Enter cash and savings: £");

        double goldSilver = readNonNegativeAmount("Enter value of gold and silver: £");

        double investments = readNonNegativeAmount("Enter zakatable investments: £");

        // Ask for eligible liabilities
        double liabilities = readNonNegativeAmount("Enter eligible liabilities: £");

        // Calculate net wealth
        double totalAssets = cash + goldSilver + investments;
        double netWealth = totalAssets - liabilities;

        if (netWealth < 0)
        {
            netWealth = 0;
        }

        System.out.println("\nTotal Assets: £" + totalAssets);
        System.out.println("Net Zakatable Wealth: £" + netWealth);

        // User enters the current Nisab value
        double nisab = readPositiveAmount("Enter current Nisab threshold: £");

        if (netWealth < nisab)
        {
            System.out.println("Your wealth is below the Nisab threshold.");
            System.out.println("No Zakat is indicated by this calculation.");
        }
        else
        {
            // Check whether the relevant lunar-year condition is met
            System.out.println("\nHas the relevant lunar-year requirement been met?");
            System.out.println("1. Yes");
            System.out.println("2. No");

            int choice = readInt("Enter your choice: ");

            if (choice == 1)
            {
                double zakat = netWealth * 0.025;

                System.out.println("\n===== ZAKAT SUMMARY =====");
                System.out.println("Net Wealth: £" + netWealth);
                System.out.println("Nisab: £" + nisab);
                System.out.println("Estimated Zakat: £" + zakat);
            }
            else if (choice == 2)
            {
                System.out.println("Zakat is not yet indicated by this simplified calculation.");
            }
            else
            {
                System.out.println("Invalid choice. Zakat has not been calculated.");
            }
        }

        System.out.println("\nThis calculator provides an estimate only.");
    }


    // Displays charity donations and calculates the total
    public static void viewSadaqah()
    {
        double totalSadaqah = 0;
        int donationCount = 0;

        System.out.println("\n===== SADAQAH TRACKER =====");
        System.out.println("Your recorded charity donations:");

        // Check each transaction to find charity expenses
        for (int i = 0; i < transactionCount; i++)
        {
            Transaction transaction = transactions[i];

            if (transaction.getType().equals("Expense") &&
                transaction.getCategory().equals("Charity"))
            {
                donationCount++;

                System.out.println(
                    donationCount + ". " +
                    transaction.getDescription() + ": £" +
                    transaction.getAmount()
                );

                totalSadaqah = totalSadaqah + transaction.getAmount();
            }
        }
        
        if (donationCount == 0)
        {
            System.out.println("No charity donations recorded yet.");
        }
        else
        {
            System.out.println("\nNumber of donations: " + donationCount);
            System.out.println("Total Sadaqah: £" + totalSadaqah);
        }
    }


}
