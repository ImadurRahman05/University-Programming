public class Transaction
{
    // Information stored for each transaction
    private String description;
    private double amount;
    private String type;
    private String category;

    // Constructor creates a new transaction
    public Transaction(String description, double amount,
                       String type, String category)
    {
        this.description = description;
        this.amount = amount;
        this.type = type;
        this.category = category;
    }

    // Returns the transaction description
    public String getDescription()
    {
        return description;
    }

    // Returns the transaction amount
    public double getAmount()
    {
        return amount;
    }

    // Returns the transaction type
    public String getType()
    {
        return type;
    }

    // Returns the transaction category
    public String getCategory()
    {
        return category;
    }
}


