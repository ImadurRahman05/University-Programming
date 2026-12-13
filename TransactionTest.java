public class TransactionTest
{
    public static void main(String[] args)
    {
        // Create a test transaction
        Transaction test = new Transaction(
            "Salary", 2000, "Income", "Income"
        );

        // Check that the transaction stores the correct values
        assert test.getDescription().equals("Salary");
        assert test.getAmount() == 2000;
        assert test.getType().equals("Income");
        assert test.getCategory().equals("Income");

        System.out.println("All tests passed!");
    }
}
