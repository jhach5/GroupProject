
/**
 * Write a description of class RewardsCard here.
 *
 * @author (Jad Hachem)
 * @version (a version number or a date)
 */
public class RewardsCard extends CreditCard
{
        private double fltRewards;
    
        RewardsCard(String strCardHolderName, String strBankName, double fltCreditLimit,
        double fltCurrentBalance, double fltInterestRate, double fltRewards)
        {
            super(strCardHolderName, strBankName, fltCreditLimit, 
            fltCurrentBalance, fltInterestRate);
            
            this.fltRewards = fltRewards;
        }
        
        public double calculateRewards(double dblAmount)
        {
            
        }
        
        public void addPurchase(double dblAmount)
        {
            
        }
    
    }
