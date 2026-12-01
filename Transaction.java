
/**
 * Description: This class will store purchase or payment type, transaction amount
 * and transaction date
 * 
 * @author (your name)
 * @version (a version number or a date)
 */


public class Transaction
{
    // Private instance variables
    private String strType;
    private float fltAmount;
    private String strDate;

    public Transaction()
    {
        this.strType = "unknown";
        this.fltAmount = 0.0f;
        this.strDate = "unknown";
    }
    public Transaction(String strType, float fltAmount, String strDate)
    {
        this.strType = strType;
        this.fltAmount = fltAmount;
        this.strDate = strDate;
    }
    
    public String getType()
    {
        return this.strType;
    }

    public float getAmount()
    {
        return this.fltAmount;
    }

    public String getDate()
    {
        return this.strDate;
    }
    
    public String[] toRowArray()
    {
        String[] arrRow = new String[3];
        arrRow[0] = this.strType;
        arrRow[1] = String.valueOf(this.fltAmount);
        arrRow[2] = this.strDate;
        return arrRow;
    }
    
    public String toString()
    {
        return this.strType + " | $" + this.fltAmount + " | Date: " + this.strDate;
    }//ujdghu
}