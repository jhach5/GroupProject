// Needed for keyboard input
import java.util.Scanner;

/**
 * Description:
 * Create a Main class that starts CreditTrack.
 * main(): Loads the saved cards, creates the menu and handles the user's choices.
 *
 * @author (Kathiron Logeesan (written with help from Claude), and alina)
 * @version (Dec, 1,2026)
 */
public class Main
{
    public static void main(String[] args)
    {
        // Create the Scanner to read from the keyboard
        Scanner input = new Scanner(System.in);
        
        // Create the card manager
        CreditCardManager manager = new CreditCardManager();
        
        //Load the saved cards
        manager.setCards(FileManager.loadCards());

        // Menu, card type and sort choices
        byte bytChoice = 0;
        byte bytType = 0;
        byte bytSort = 0;
        
        // Text entered by the user
        String strCardHolderName;
        String strBankName;
        String strSchoolName;
        String strSearch;
    
        // Numbers entered by the user
        float dblCreditLimit = 0;
        float dblCurrentBalance = 0;
        float dblInterestRate = 0;
        float fltRewardRate = 0;
        float fltAmount = 0;
        int intGraduationYear = 0;
        
        
        // True when the input is not valid
        boolean bolError;

        // Repeat the menu until the user exits
        do
        {
            // Ask for a menu choice
            do
            {
                // No error yet
                bolError = false;
                try
                {
                    // Show the menu and convert the choice to a number
                    System.out.println(
                            "CreditTrack\n"
                            + "1. Add a credit card\n"
                            + "2. Remove a credit card\n"
                            + "3. View all credit cards\n"
                            + "4. Search for a credit card\n"
                            + "5. Sort credit cards\n"
                            + "6. Record a purchase\n"
                            + "7. Make a payment\n"
                            + "8. View transaction history\n"
                            + "9. Save information\n"
                            + "10. Exit");
                            
                    bytChoice = Byte.parseByte(input.nextLine());
                    // Check for values that are not allowed
                    if (bytChoice < 1 || bytChoice > 10)
                    {
                        bolError = true;
                    }
                }
                catch (Exception e)
                {
                    // The input was not a valid number
                    bolError = true;
                }
                
                // Show an error message
                if (bolError)
                {
                    System.out.println("Enter a number from 1 to 10.");
                }
            }
            while (bolError);
            
            
            //create a swithc statment that will get users number 1-10 and 
            //assign it to a specific case
            switch (bytChoice)
            {
                case 1:
                    //will add credit card
                    //ask user to add a credit card 
                    System.out.println("Select credit card type:");
                    System.out.println("1. Regular Card");
                    System.out.println("2. Rewards Card");
                    System.out.println("3. Student Card");
                    //parse to byte for scanner 
                    bytType = Byte.parseByte(input.nextLine());
                    
                    //create a while loop to ensure user is putting
                    //valid choices 
                    while(bytType <1 || bytType>3)
                    {
                        //create the error message
                        System.out.println("Invalid choice. Enter 1, 2, or 3");
                        //parse to a byte again
                        bytType = Byte.parseByte(input.nextLine());
                    }
                    
                    // Ask the user for there info
                    //ask for name 
                    System.out.println("Enter cardholder name:");
                    strCardHolderName = input.nextLine();
                    
                    //ask for bank name
                    System.out.println("Enter bank name:");
                    strBankName = input.nextLine();
                    
                    //ask for credit limit
                    System.out.println("Enter credit limit:");
                    //dblCreditLimit = Double.parseDouble(input.nextLine());
                    
                    //ask for current balance
                    System.out.println("Enter current balance:");
                    //dblCurrentBalance = Double.parseDouble(input.nextLine());
                    
                    //ask for intrest rate
                    System.out.println("Enter interest rate:");
                    //dblInterestRate = Double.parseDouble(input.nextLine());
                    
                    //create an if sttamnet to see what card type user wants
                    if(bytType==1)
                    {
                        CreditCard crd= new CreditCard(strCardHolderName, strBankName,
                        dblCreditLimit, dblCurrentBalance, dblInterestRate);
                        
                        //add the card to the manger arraylist
                        manager.addCard(crd);
                    }
                    break;
                case 2: 
                    //will remove credit card
                    break;
                case 3:
                    //will view all the credit cards
                    break;
                case 4: 
                    //will search for a credit card
                    break;
                case 5:
                    //sort credit cards
                    break;
                case 6:
                    //will record a purcahse
                    break;
                case 7:
                    //makes a payment
                    break;
                case 8:
                    //view transaction history 
                    break;
                case 9:
                    //save info
                    break;
                case 10:
                    //will exit system
                    System.out.println("Thank you for using CreditTrack!");
                    break;
            }
        }while(bytChoice!=10);
        
    
        
    
    }
}