
/**
 * Description: This class will store all of the creditcard info aswell as
 * the student specific vars such as schools nae and the graduation year 
 *
 * @author (Alina Rehman)
 * @version (Dec 2, 2026)
 */
public class StudentCard extends CreditCard
{
   //create a var of type string that will hold the students 
   //school name
   private String strSchoolName;
   //create a var of tyoe double to see what the users
   //graduation year is 
   private double dblGradYear;
   
   //create a consturctor for the student card
   StudentCard(String strCardHolderName, String strBankName, double dblCreditLimit, double dblCurrentBalance, double dblInterestRate, String strSchoolName)
   { 
       //call super class from credit card to send in all the info
       super(strCardHolderName, strBankName, dblCreditLimit, dblCurrentBalance, dblInterestRate);
        
       //create the constructor for the schoolname
       this.strSchoolName = strSchoolName;
        
   }
   
   //create a default consturctor 
   StudentCard()
   {
       //call super class from credit card to send in all the info
       super("Unknown", "Unknown", 0, 0, 0);
        
       //create the constructor for the schoolname
       this.strSchoolName = "Unknown";
   }
   
   //create a getter for private var school name 
   public String getSchoolName()
   {
       //return the var
       return this.strSchoolName;
   }
   
   //create a toString for the studentCard
   public String toString()
   {
       return super.toString()+ "School Name: "+this.strSchoolName;
   }
}