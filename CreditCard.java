/**
 * Write a description of class hi here.
 *
 * @author (Jad Hachem)
 * @version (a version number or a date)
 */
import java.io.Serializable;
public class CreditCard implements Serializable
{
    //declare variables of type string
    private String strCardHolderName, strBankName; 
    //declare variables of type float
    private double fltCreditLimit, fltCurrentBalance, fltInterestRate;
    //declare variables of type float
    private double dblCreditLimit, dblCurrentBalance, dblInterestRate;
    //declare array of type string
    private String[][] arrTransactions;
    //declare variable of type byte
    private byte bytTransactionsCount;
    
    
    CreditCard(String strCardHolderName, String strBankName, double dblCreditLimit,
    double dblCurrentBalance, double dblInterestRate)
    {
        this.strCardHolderName = strCardHolderName;
        this.strBankName = strBankName;
        this.dblCreditLimit = dblCreditLimit;
        this.dblCurrentBalance = dblCurrentBalance;
        this.dblInterestRate = dblInterestRate;
    }
    
    public double getCreditLimit()
    {
        return this.dblCreditLimit;
    }
    
    public double getCurrentBalance()
    {
        return this.dblCurrentBalance;
    }
    
    public double getInterestRate()
    {
        return this.dblInterestRate;
    }
    
    public double calculateAvailableCredit()
    {
        
    }
    
    public float calculateUtilization()
    {
        
    }
    
    public void purchaseAmount(double dblAmount)
    {
        
    }
    
    public void printTransaction()
    {
        
    }
    
    public double GetBank()
    {
        
    }
        
    
} 