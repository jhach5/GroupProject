/**
 * Write a description of class hi here.
 *
 * @author (Jad Hachem)
 * @version (a version number or a date)
 */
import java.io.Serializable;
public class CreditCard extends Transaction implements Serializable 
{
    //declare variables of type string
    private String strCardHolderName, strBankName; 
    //declare variables of type float
    //why is there two diff vard for limit etc 
    private double fltCreditLimit, fltCurrentBalance, fltInterestRate;
    //declare variables of type float
    private double dblCreditLimit, dblCurrentBalance, dblInterestRate;
    //declare 2dArray of type string
    private String[] arrTransactions;
    //declare variable of type byte
    private byte bytTransactionsCount;
    //declare variable of type byte for recursion
    byte bytIndex;
    
    
    CreditCard(String strCardHolderName, String strBankName, double dblCreditLimit,
    double dblCurrentBalance, double dblInterestRate)
    {
        this.strCardHolderName = strCardHolderName;
        this.strBankName = strBankName;
        this.dblCreditLimit = dblCreditLimit;
        this.dblCurrentBalance = dblCurrentBalance;
        this.dblInterestRate = dblInterestRate;
        
        bytTransactionsCount++;
    }
    
    public String getCardHolderName()
    {
        return this.strCardHolderName;
    }
    
    public void setCardHolderName(String CardHolderName)
    {
        this.strCardHolderName = CardHolderName;
    }
    
    public String getBankName()
    {
        return this.strBankName;
    }
    
    public void setBankName(String BankName)
    {
        this.strBankName = BankName;
    }
    
    public double getCreditLimit()
    {
        return this.dblCreditLimit;
    }
    
    public void setCreditLimit(double creditLimit)
    {
        this.dblCreditLimit = creditLimit;
    }
    
    public double getCurrentBalance()
    {
        return this.dblCurrentBalance;
    }
    
    public void setCurrentBalance(double currentBalance)
    {
        this.dblCurrentBalance = currentBalance;
    }
    
    public double getInterestRate()
    {
        return this.dblInterestRate;
    }
    
    public void setInterestRate(double interestRate)
    {
        this.dblInterestRate = interestRate;
    }
    
    public double calculateAvailableCredit()
    {
        double AvailableCredit;
        
        AvailableCredit = (this.dblCreditLimit - this.dblCurrentBalance);
        
        return  AvailableCredit;
    }
    
    public float calculateUtilization()
    {
        float CreditUtilization;
        
        CreditUtilization = (float)((this.dblCurrentBalance / this.dblCreditLimit)*100);
        
        return CreditUtilization;
    }
    
    public double purchaseAmount()
    {
        double PurchaseAmount;
        
        PurchaseAmount = (this.dblCurrentBalance + super.getAmount());
        
        return PurchaseAmount;
    }
    
    public void printMain()
    {
        byte printTransactionMain;
        
        printTransactionMain = printTransaction(this.bytTransactionsCount, (byte)0);
    }
    
    public byte printTransaction(byte bytTransactionsCount, byte index)
    {
        if(index <= 
    }
    
    public String toString()
    {
        return "The available credit on this card is: " + calculateAvailableCredit()
        + "\nThe Credit Utilization percentage is: " + calculateUtilization();
    }
} 