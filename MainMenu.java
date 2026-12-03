// Needed for keyboard input
import java.util.Scanner;

/**
 * Description:
 * Create a Main class that starts CreditTrack.
 * main(): Loads the saved cards, creates the menu and handles the user's choices.
 *
 * @author (Kathiron Logeesan, written with help from Claude)
 * @version (Dec, 1,2026)
 */
public class MainMenu
{
    public static void main(String[] args)
    {
        // Create the Scanner to read from the keyboard
        Scanner input = new Scanner(System.in);
        // Create the card manager
        
        CreditCardManager manager = new CreditCardManager();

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
        float fltCreditLimit = 0;
        float fltCurrentBalance = 0;
        float fltInterestRate = 0;
        float fltRewardRate = 0;
        float fltAmount = 0;
        int intGraduationYear = 0;
        
        // True when the input is not valid
        boolean bolError;
        
        String strResponse;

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
            
            System.out.println("Would you like to exit?");
            
            strResponse = new Scanner(System.in).nextLine();
        }while(strResponse.equalsIgnoreCase("no"));
    }
}