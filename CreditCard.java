
/**
 * Write a description of class hi here.
 *
 * @author (Jad Hachem)
 * @version (a version number or a date)
 */
public class CreditCard
{
    
        //declare variables of type string
        private String strCardHolderName, strBankName;
        
        //declare variables of type float
        private double fltCreditLimit, fltCurrentBalance, fltInterestRate;
        
        //declare array of type string
        private String[][] arrTransactions;
        
        //declare variable of type byte
        private byte bytTransactionsCount;
        
        
        CreditCard(String strCardHolderName, String strBankName, double fltCreditLimit,
        double fltCurrentBalance, double fltInterestRate)
        {
            this.strCardHolderName = strCardHolderName;
            this.strBankName = strBankName;
            this.fltCreditLimit = fltCreditLimit;
            this.fltCurrentBalance = fltCurrentBalance;
            this.fltInterestRate = fltInterestRate;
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
        
        
    
    
}