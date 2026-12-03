
/**
 * Description: This class will store purchase or payment type, transaction amount
 * and transaction date
 * 
 * @author (Daniele)
 * @version (a version number or a date)
 * @version (Dec 1, 2026)
 */
public class Transaction
{
    // Private instance variables
    private String strType;
    private double dblAmount;
    private String strDate;
    // Default constructor i
    public Transaction()
    {
        this.strType = "unknown";
        this.dblAmount = 0.0f;
        this.strDate = "unknown";
    }
    // Default constructor initializes fields with placeholder values

    public Transaction(String strType, double dblAmount, String strDate)

    {
        this.strType = strType;
        this.dblAmount = dblAmount;
        this.strDate = strDate;
    }
    // Returns the type of transactio
    public String getType()
    {
        return this.strType;
    }
    // Returns the monetary amount of the transaction

    public double getAmount()

    {
        return this.dblAmount;
    }
    // Returns the date when the transaction occurred
    public String getDate()
    {
        return this.strDate;
    }
    // Converts transaction attributes into a 3-element String array for the 2D history table
    public String[] toRowArray()
    {
        String[] arrRow = new String[3];
        arrRow[0] = this.strType;
        arrRow[1] = String.valueOf(this.dblAmount);
        arrRow[2] = this.strDate;
        return arrRow;
    }
    // Returns a formatted summary string of the transaction
    public String toString()
    {
        return this.strType + " | $" + this.dblAmount + " | Date: " + this.strDate;
    }
}