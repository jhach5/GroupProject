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

    //declare array of type string
    private String[][] arrTransactions= new String[100][3];

    //declare variable of type byte


    private byte bytTransactionsCount;
    //declare variable of type byte for recursion
    byte bytIndex;

    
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
        if(this.dblCreditLimit == 0)
        {
            return 0;
        }
        
        float CreditUtilization;
        
        CreditUtilization = (float)((this.dblCurrentBalance / this.dblCreditLimit)*100);
        
        return CreditUtilization;
    }
    
    public void addPurchase(double dblAmount, String strDate)
    {
        //add purchase amount to current balance
        this.dblCurrentBalance = this.dblCurrentBalance + dblAmount;
        
        //record the purchase in transaction history
        addTransaction("Purchase", String.valueOf(dblAmount), strDate);
    }
    
    public void addTransaction(String strType, String strAmount, String strDate)

    {

        byte printTransactionMain;
        
        printTransactionMain = printTransaction(this.bytTransactionsCount, (byte)0);
    }
    
    public byte printTransaction(byte bytTransactionsCount, String strType,
    String strAmount, String strDate)
    {
        if(bytTransactionsCount < arrTransactions.length)
        {
            //adds at the transaction number row, and transaction type column
            arrTransactions[bytTransactionsCount][0] = strType;
            //adds at the transaction number row, and transaction amount column
            arrTransactions[bytTransactionsCount][1] = strAmount;
            //adds at the transaction number row, and transaction date column
            arrTransactions[bytTransactionsCount][2] = strDate;

            //Transaction variable increments
            bytTransactionsCount++;
        }
        else
        {
            //if limit is reached, output is printed
            System.out.println("Transaction limit reached.");
        }
    }
    
    public void mainPrintTransaction()
    {
        //call method and set starting point
        printTransaction(0);
    }
    
    public void makePayment(double dblAmount, String strDate)
    {
        //subtract payment from current balance
        this.dblCurrentBalance = this.dblCurrentBalance - dblAmount;
    
        //record payment in transaction history
        addTransaction("Payment", String.valueOf(dblAmount), strDate);
    }
    
    public void printTransaction(int index)
    {
        //base case
        if(index >= bytTransactionsCount)
        {
            return;
        }
        
        //this indicates the transaction its at
        System.out.println("Transaction " + (index + 1));
        //column 1 is where transaction types are
        System.out.println("Transaction type" + arrTransactions[index][0]);
        //column 2 is where transaction amount is
        System.out.println("Transaction amount" + arrTransactions[index][1]);
        //column 3 is where transaction date is 
        System.out.println("Transaction date" + arrTransactions[index][2] + "\n");
        
        //recursive call
        printTransaction(index + 1);

    }
    
    public String toString()
    {
        return "The available credit on this card is: " + calculateAvailableCredit()
        + "\nThe Credit Utilization percentage is: " + calculateUtilization();
    }
} 
