

/**Credit card class

/**
 * This class contains all the code needed to hold the
 * credit card information. It possess private instance variables to keep
 * the credit information confidential. Getters and setters were used to
 * call and set these variables. Calculation methods were created to output
 * all information the user could be looking for regarding their credit card.
 *
 * @author (Jad Hachem)
 * @version (Dec 1)
 */

//import serializable 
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
    private byte bytTransactionsCount=0;
    
    //create constructor methods
    CreditCard(String strCardHolderName, String strBankName, double dblCreditLimit,
    double dblCurrentBalance, double dblInterestRate)
    {
        //Set variables to parameters
        this.strCardHolderName = strCardHolderName;
        this.strBankName = strBankName;
        this.dblCreditLimit = dblCreditLimit;
        this.dblCurrentBalance = dblCurrentBalance;
        this.dblInterestRate = dblInterestRate;
    }
    
    //create a default constructor for creditcard
    CreditCard()
    {
        //set variables to default numbers/output
        this.strCardHolderName = "Unknown";
        this.strBankName = "Unknown";
        this.dblCreditLimit = 0.0;
        this.dblCurrentBalance =0.0;
        this.dblInterestRate = 0.0;
    }

    //create getter for cardHolderName
    public String getCardHolderName()
    {
        //return variable for getter
        return this.strCardHolderName;
    }
    
    //create setter for cardholdername taking in cardHolderName
    //in order to set it
    public void setCardHolderName(String CardHolderName)
    {
        //set variable to parameter
        this.strCardHolderName = CardHolderName;
    }
    
    //create getter for BankName
    public String getBankName()
    {
        //return variable for getter
        return this.strBankName;
    }
    
    //create setter for BankName taking in BankName
    //in order to set it
    public void setBankName(String BankName)
    {
         //set variable to parameter
        this.strBankName = BankName;
    }
   
    //create getter for CreditLimit
    public double getCreditLimit()
    {
        //return variable for getter
        return this.dblCreditLimit;
    }
    
    //create setter for CreditLimit taking in CreditLimit
    //in order to set it
    public void setCreditLimit(double creditLimit)
    {
        //set variable to parameter
        this.dblCreditLimit = creditLimit;
    }
    
    //create getter for CurrentBalance
    public double getCurrentBalance()
    {
        //return variable for getter
        return this.dblCurrentBalance;
    }
    
    //create setter for CurrentBalance taking in currentBalance
    //in order to set it
    public void setCurrentBalance(double currentBalance)
    {
        //set variable to parameter
        this.dblCurrentBalance = currentBalance;
    }
    
    //create getter for InterestRate
    public double getInterestRate()
    {
        //return variable for getter
        return this.dblInterestRate;
    }
    
    //create setter for InterestRate taking in interestRate
    //in order to set it
    public void setInterestRate(double interestRate)
    {
        //set variable to parameter
        this.dblInterestRate = interestRate;
    }
    
    //Create method to calculate the available credit on card
    public double calculateAvailableCredit()
    {
        //declare availablecredit variable
        double AvailableCredit;
        
        //set variable to calculations needed
        AvailableCredit = (this.dblCreditLimit - this.dblCurrentBalance);
        
        //return available credit
        return AvailableCredit;
    }
    
    //This method calculates the utilization
    public float calculateUtilization()
    {
        //if statement to return 0 if the creditLimit = 0
                if(this.dblCreditLimit == 0)
        {
            return 0;
        }
        
        ///declare variable of type float
        float CreditUtilization;
        
        //set variable to calculations needed to figure out the percentage
        CreditUtilization = (float)((this.dblCurrentBalance / this.dblCreditLimit)*100);
        
        //return the creditUtilization variable
        return CreditUtilization;
    }
    
    //Method that keeps track of the purchase amount
    public double purchaseAmount(double dblAmount)
    {
        //declare variable of type double
        double PurchaseAmount;
    
        //set variable to calculations needed
        PurchaseAmount = this.dblCurrentBalance + dblAmount;
    
        //return the purchase amount
        return PurchaseAmount;
    }
    
    //method to add any transaction(from main)
    public void addTransaction(String strType, String strAmount, String strDate)
    {
        //if statement for when transaction limit has been met
        if (bytTransactionsCount < arrTransactions.length)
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
    
    //create toString to output available credit and the credit utilization
    public String toString()
    {
        return "The available credit on this card is: " + calculateAvailableCredit()
        + "\nThe Credit Utilization percentage is: " + calculateUtilization();
    }
}
