
/**
 * Description: This class will store purchase or payment type, transaction amount
 * and transaction date
 * 
 * @author (Daniele)
 * @version (a version number or a date)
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

    public String getDate()
    {
        return this.strDate;
    }
    
    public String[] toRowArray()
    {
        String[] arrRow = new String[3];
        arrRow[0] = this.strType;
        arrRow[1] = String.valueOf(this.dblAmount);
        arrRow[2] = this.strDate;
        return arrRow;
    }
    
    public String toString()
    {
        return this.strType + " | $" + this.dblAmount + " | Date: " + this.strDate;
    }
}