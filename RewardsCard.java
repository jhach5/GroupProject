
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
<<<<<<< HEAD
            return this.dblRewards;
=======
           //return //create tge double transactuions 
>>>>>>> 6bbfe258c1aafdd1b999fd58052e2443dea2c888
        }
        
<<<<<<< HEAD
        @override
        public void addPurchase()
=======
        //records the purchase on the balance and adds the earned cashback rewards
        public void addPurchase(double dblAmount)
>>>>>>> 6bbfe258c1aafdd1b999fd58052e2443dea2c888
        {
<<<<<<< HEAD
            double totalCredit;
            
            totalCredit = (this.dblRewards + super.dblCurrentBalance);
=======
            //is it printing? might need to fix, recording as in storing??
            //System.out.println(dblAmount+dblCashBackRate);
>>>>>>> 6bbfe258c1aafdd1b999fd58052e2443dea2c888
        }
    
    }
