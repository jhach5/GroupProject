/**
 * Write a description of class hi here.
 *
 * @author (Jad Hachem)
 * @version (Dec 1)
 */
import java.io.Serializable;
public class CreditCard implements Serializable 
{
    //declare variables of type string
    private String strCardHolderName, strBankName; 
    //declare variables of type double
    private double dblCreditLimit, dblCurrentBalance, dblInterestRate;
    //declare 2dArray of type string
    private String[] arrTransactions;
    //declare variable of type byte


    private byte bytTransactionsCount;
    //declare variable of type byte for recursion
    byte bytIndex;
    

    private byte bytTransactionsCount=0;

    private byte bytTransactionsCount=0;


    private byte bytTransactionsCount=0;

    private byte bytTransactionsCount=0;

    
    CreditCard(String strCardHolderName, String strBankName, double dblCreditLimit,
    double dblCurrentBalance, double dblInterestRate, String[][] arrTransactions)
    {
        this.strCardHolderName = strCardHolderName;
        this.strBankName = strBankName;
        this.dblCreditLimit = dblCreditLimit;
        this.dblCurrentBalance = dblCurrentBalance;
        this.dblInterestRate = dblInterestRate;


        
        bytTransactionsCount++;

        //set the 2d array indexs to the constantcs 
        this.arrTransactions= new String[100][3];

        //set the 2d array indexs to the constantcs 
        this.arrTransactions= new String[100][3];


        //set the 2d array indexs to the constantcs 
        this.arrTransactions= new String[100][3];

        //set the 2d array indexs to the constantcs 
        this.arrTransactions= new String[100][3];

    }
    
    //create a default constructor for creditcard
    CreditCard()
    {
        this.strCardHolderName = "Unknown";
        this.strBankName = "Unknown";
        this.dblCreditLimit = 0.0;
        this.dblCurrentBalance =0.0;
        this.dblInterestRate = 0.0;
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