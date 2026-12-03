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
        

        public double getRewards()
        {
            return this.dblRewards;
        }
        
        //computes the cashback rewards earned for a given purchase amount
        public double calculateRewards(double dblAmount)
        {

        }
        


    @override
    public void addPurchase()
    {

        double totalCredit;
            
        totalCredit = (this.dblRewards + super.dblCurrentBalance);


    }
    
    public double getRewards()
    {
        return this.dblRewards;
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
    public void addPurchase(double dblAmount, String strDate)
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
    
}

