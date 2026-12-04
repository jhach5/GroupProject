

/**
 * 
 * This class contains information and calculations needed for the
 * rewards card. This class bring in the instance variables from credit
 * card class. Methods are created in order to run the calculations for
 * the rewards card.
 *
 * @author (Jad Hachem)
 * @version (12/4/2026)
 */
//extend credit card class
public class RewardsCard extends CreditCard
{
        //declare private variable of type double
        private double dblRewards;
    
        //create constructors method that brings in variables 
        //from creditCard class and dblRewards
        RewardsCard(String strCardHolderName, String strBankName, double dblCreditLimit,
        double dblCurrentBalance, double dblInterestRate, double dblRewards)
        {
            //use super to bring in variables from creditCard class
            super(strCardHolderName, strBankName, dblCreditLimit, 
            dblCurrentBalance, dblInterestRate);
            
            //set variable to parameter
            this.dblRewards = dblRewards;
        }
        
        //create getter for Rewards
        public double getRewards()
        {
            return this.dblRewards;
        }
        
        //create setter for rewards
        public void setRewards(double Rewards)
        {
            this.dblRewards = dblRewards;
        }
        
        //computes the cashback rewards earned for a given purchase amount
        public double calculateRewards(double dblAmount)
        {
            //declare variable of type double, to calculate cashback
            double dblCashBack;
            //set variable equal to calculations
            dblCashBack = dblAmount * (this.dblRewards / 100);
            //return variable
            return dblCashBack; 
        }
        
        //records the purchase on the balance and adds the earned cashback rewards
        public void addPurchase(double dblAmount)
        {
            double dblCashBack;

            //Calculate cashback
            dblCashBack = calculateRewards(dblAmount);

            //Update the current credit card balance
            setCurrentBalance(getCurrentBalance() + dblAmount);

            //Add cashback rewards
            this.dblRewards = this.dblRewards + dblCashBack;

            //Record the purchase transaction in the method created in the 
            //credit card class.
            addTransaction("Purchase", "" + dblAmount, "Purchase Date");
        }
        
        //create toString 
        public String toString()
        {
            return super.toString() + "\nRewards Rate: " + this.dblRewards;
        }
    
    }

