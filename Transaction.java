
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
    private float fltAmount;
    private String strDate;
    // Default constructor i
    public Transaction()
    {
        this.strType = "unknown";
        this.fltAmount = 0.0f;
        this.strDate = "unknown";
    }
    // Default constructor initializes fields with placeholder values
    public Transaction(String strType, float fltAmount, String strDate)
    {
        this.strType = strType;
        this.fltAmount = fltAmount;
        this.strDate = strDate;
    }
    // Returns the type of transactio
    public String getType()
    {
        return this.strType;
    }
    // Returns the monetary amount of the transaction
    public float getAmount()
    {
        return this.fltAmount;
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
        arrRow[1] = String.valueOf(this.fltAmount);
        arrRow[2] = this.strDate;
        return arrRow;
    }
    // Returns a formatted summary string of the transaction
    public String toString()
    {
        return this.strType + " | $" + this.fltAmount + " | Date: " + this.strDate;
    }
}