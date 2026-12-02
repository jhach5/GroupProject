
/**
 * Write a description of class RewardsCard here.
 *
 * @author (Jad Hachem)
 * @version (a version number or a date)
 */
public class RewardsCard extends CreditCard
{
        private double dblRewards;
    
        RewardsCard(String strCardHolderName, String strBankName, double dblCreditLimit,
        double dblCurrentBalance, double dblInterestRate, double dblRewards)
        {
            super(strCardHolderName, strBankName, dblCreditLimit, 
            dblCurrentBalance, dblInterestRate);
            
            this.dblRewards = dblRewards;
        }
        
        public double getRewards()
        {
            return this.dblRewards;
        }
        
        //computes the cashback rewards earned for a given purchase amount
        public double calculateRewards(double dblAmount)
        {
           //return //create tge double transactuions 
        }
        
        //records the purchase on the balance and adds the earned cashback rewards
        public void addPurchase(double dblAmount)
        {
            //is it printing? might need to fix, recording as in storing??
            //System.out.println(dblAmount+dblCashBackRate);
        }
    
    }
