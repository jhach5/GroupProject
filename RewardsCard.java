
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
        
        public double calculateRewards(double dblAmount)
        {
            return this.dblRewards;
        }
        
        @override
        public void addPurchase()
        {
            double totalCredit;
            
            totalCredit = (this.dblRewards + super.dblCurrentBalance);
        }
    
    }
