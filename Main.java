/**
 * Description:
 * main(): Loads the saved cards, creates the menu and handles the user's choices.
 * @author (Kathiron Logeesan, and alina)
 * @version (Dec, 1,2026)
 */
// Needed for keyboard input
import java.util.Scanner;
public class Main
{
    public static void main(String[] args)
    {
        //Create the Scanner to read from the keyboard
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
        String strDate="";
    
        // Numbers entered by the user
        double dblCreditLimit = 0;
        double dblCurrentBalance = 0;
        double dblInterestRate = 0;
        double dblRewardRate = 0;
        double dblAmount = 0;
        
        
        // True when the input is not valid
        boolean bolError;

        // Repeat the menu until the user exits/// done by kathiron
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
                    "=====================CREDIT TRACK MENU====================\n"
                            + "1. Add a credit card\n"
                            + "2. Remove a credit card\n"
                            + "3. View all credit cards\n"
                            + "4. Search for a credit card\n"
                            + "5. Sort credit cards\n"
                            + "6. Record a purchase\n"
                            + "7. Make a payment\n"
                            + "8. View transaction history\n"
                            + "9. Save information\n"
                            + "10. Exit\n"
                            +"==========================================================");
                            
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
            //assign it to a specific case// done by alina and daniele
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
                    bolError = true;
                    while (bolError)
                    {
                        try
                        {
                            bytType = Byte.parseByte(input.nextLine());
                
                            if (bytType >= 1 && bytType <= 3)
                            {
                                bolError = false;
                            }
                            else
                            {
                                System.out.println("Invalid choice. Enter 1, 2, or 3");
                            }
                        }
                        catch (Exception e)
                        {
                            System.out.println("Invalid input. Enter 1, 2, or 3");
                        }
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
                    //error trap
                    bolError = true;
                    while (bolError)
                    {
                        try
                        {
                            dblCreditLimit = Double.parseDouble(input.nextLine());
                
                            if (dblCreditLimit > 0)
                            {
                                bolError = false;
                            }
                            else
                            {
                                System.out.println("Credit limit must be greater than 0. Try again:");
                            }
                        }
                        catch (Exception e)
                        {
                            System.out.println("Invalid input. Enter a number:");
                        }
                    }
                
                    //ask for current balance
                    System.out.println("Enter current balance:");
                    //set to true to re do error trap
                    bolError = true;
                    //error trap the balance
                    while (bolError)
                    {
                        try
                        {
                            dblCurrentBalance = Double.parseDouble(input.nextLine());
                
                            //check if balance is less than 0 or higher than credit limit
                            if (dblCurrentBalance >= 0 && dblCurrentBalance <= dblCreditLimit)
                            {
                                bolError = false;
                            }
                            else
                            {
                                System.out.println("Balance must be between $0 and your credit limit. Try again:");
                            }
                        }
                        catch (Exception e)
                        {
                            System.out.println("Invalid input. Enter a number:");
                        }
                    }
                
                    //ask for interest rate
                    System.out.println("Enter interest rate:");
                
                    //error trap the interest rate
                    bolError = true;
                    while (bolError)
                    {
                        try
                        {
                            dblInterestRate = Double.parseDouble(input.nextLine());
                
                            if (dblInterestRate >= 0)
                            {
                                bolError = false;
                            }
                            else
                            {
                                System.out.println("Interest rate cannot be negative. Try again:");
                            }
                        }
                        catch (Exception e)
                        {
                            System.out.println("Invalid input. Enter a number:");
                        }
                    }
                
                    //create an if statement to see what card type user wants
                    if (bytType == 1)
                    {
                        //create the credit card
                        CreditCard crd = new CreditCard(strCardHolderName, strBankName,
                        dblCreditLimit, dblCurrentBalance, dblInterestRate);
                
                        //add the card to the manager arraylist
                        manager.addCard(crd);
                
                        //output success message
                        System.out.println("Credit card successfully added!");
                    }
                    else if (bytType == 2)
                    {
                        // Ask user for rewards rate
                        System.out.println("Enter rewards rate:");
                
                        // Error trap for rewards rate
                        bolError = true;
                        while (bolError)
                        {
                            try
                            {
                                dblRewardRate = Double.parseDouble(input.nextLine());
                
                                if (dblRewardRate >= 0)
                                {
                                    bolError = false;
                                }
                                else
                                {
                                    System.out.println("Rewards rate cannot be negative. Try again:");
                                }
                            }
                            catch (Exception e)
                            {
                                System.out.println("Invalid input. Enter a number:");
                            }
                        }
                
                        // Create rewards card
                        RewardsCard crd = new RewardsCard(strCardHolderName, strBankName,
                        dblCreditLimit, dblCurrentBalance, dblInterestRate, dblRewardRate);
                
                        // Add card to manager
                        manager.addCard(crd);
                
                        // Display success message
                        System.out.println("Rewards card successfully added!");
                    }
                    else if (bytType == 3)
                    {
                        //ask for school name
                        System.out.println("Enter school name:");
                        strSchoolName = input.nextLine();
                
                        //create a student card
                        StudentCard crd = new StudentCard(strCardHolderName, strBankName,
                        dblCreditLimit, dblCurrentBalance, dblInterestRate, strSchoolName);
                
                        //add card to manager
                        manager.addCard(crd);
                
                        //output success message
                        System.out.println("Student card successfully added!");
                    }
                
                    System.out.println("To save your information select 9 on menu!");
                    //take user back to menu
                    System.out.println("Taking you back to menu....");
                    try {
                        Thread.sleep(4000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                
                    System.out.println('\u000C');
                    break;

                    
                case 2: 
                    //will remove credit card
                    System.out.println("Enter bank name to remove:");
                    strSearch = input.nextLine();
                    if (manager.removeCard(strSearch))
                    {
                        System.out.println("Credit card removed successfully.");
                    }
                    else
                    {
                        System.out.println("Card not found.");
                    }
                    
                    System.out.println("Taking you back to menu....");
                    try {
                        // Pauses execution for 2 seconds (2000 milliseconds)
                        Thread.sleep(3000);
                    } catch (InterruptedException e) {
                        // Restore interrupted status
                        Thread.currentThread().interrupt();
                    }
                    
                    //Clearing the screen after user input
                    System.out.println('\u000C');
                    break;
                    
                case 3:
                    // View all credit cards
                    if (manager.getCards().isEmpty())
                    {
                        System.out.println("No credit cards found.");
                    }
                    else
                    {
                        for (int i = 0; i < manager.getCards().size(); i++)
                        {
                            CreditCard card = manager.getCards().get(i);
                            System.out.println(card);
                            if (card.calculateUtilization() > 30)
                            {
                                System.out.println("Warning: High credit utilization!");
                            }
                            System.out.println("--------------------");
                        }
                    }
                    
                    System.out.println("Taking you back to menu....");
                    try {
                        // Pauses execution for 2 seconds (2000 milliseconds)
                        Thread.sleep(7000);
                    } catch (InterruptedException e) {
                        // Restore interrupted status
                        Thread.currentThread().interrupt();
                    }
                    
                    //Clearing the screen after user input
                    System.out.println('\u000C');
                    break;
                    
                case 4: 
                    //will search for a credit card
                    System.out.println("Enter bank name to search:");
                    strSearch = input.nextLine();
                    CreditCard isfound = manager.searchCard(strSearch);
                    if (isfound != null)
                    {
                        System.out.println(isfound);
                        System.out.println("Available Credit: $" + isfound.calculateAvailableCredit());
                        System.out.println("Utilization: " + isfound.calculateUtilization() + "%");
                    }
                    else
                    {
                        System.out.println("Card not found.");
                    }
                    System.out.println("Taking you back to menu....");
                    try {
                        // Pauses execution for 2 seconds (2000 milliseconds)
                        Thread.sleep(3000);
                    } catch (InterruptedException e) {
                        // Restore interrupted status
                        Thread.currentThread().interrupt();
                    }
                    //clear stream
                    System.out.println('\u000C');
                    break;
                    
                case 5:
                    //sort credit cards
                    manager.sortCards();
                    System.out.println("Credit cards sorted by current balance.");
                    
                    System.out.println("Taking you back to menu....");
                    try {
                        // Pauses execution for 2 seconds (2000 milliseconds)
                        Thread.sleep(3000);
                    } catch (InterruptedException e) {
                        // Restore interrupted status
                        Thread.currentThread().interrupt();
                    }
                    
                    //Clearing the screen after user input
                    System.out.println('\u000C');
                    break;
                    
                case 6:
                    // Record a purchase
                    System.out.println("Enter bank name:");
                    strSearch = input.nextLine();
                    CreditCard purchaseCard = manager.searchCard(strSearch);

                    if (purchaseCard == null)
                    {
                        System.out.println("Card not found.");
                    }
                    else
                    {
                        System.out.println("Enter purchase amount:");

                        bolError = true;
                        while (bolError)
                        {
                            try
                            {
                                dblAmount = Double.parseDouble(input.nextLine());

                                if (dblAmount > 0 && dblAmount <= purchaseCard.calculateAvailableCredit())
                                {
                                    bolError = false;
                                }
                                else
                                {
                                    System.out.println("Purchase must be greater than 0 and cannot exceed available credit. Try again:");
                                }
                            }
                            catch (Exception e)
                            {
                                System.out.println("Invalid input. Enter a number:");
                            }
                        }

                        System.out.println("Enter purchase date:");

                        bolError = true;
                        while (bolError)
                        {
                            strDate = input.nextLine();
                        
                            if (!strDate.equals(""))
                            {
                                bolError = false;
                            }
                            else
                            {
                                System.out.println("Date cannot be empty. Enter purchase date:");
                            }
                        }

                        // Create transaction
                        Transaction t = new Transaction("Purchase", dblAmount, strDate);

                        // Update balance
                        purchaseCard.setCurrentBalance(purchaseCard.getCurrentBalance() + t.getAmount());

                        // Add transaction to history
                        purchaseCard.addTransaction(t.getType(), Double.toString(t.getAmount()), t.getDate());

                        System.out.println("Recorded: " + t);
                    }
                    
                    System.out.println("Taking you back to menu....");
                    try {
                        // Pauses execution for 2 seconds (2000 milliseconds)
                        Thread.sleep(3000);
                    } catch (InterruptedException e) {
                        // Restore interrupted status
                        Thread.currentThread().interrupt();
                    }

                    System.out.println('\u000C');
                    break;
                        
                case 7:
                    
                    System.out.println("Enter bank name:");
                    strSearch = input.nextLine();
                    CreditCard paymentCard = manager.searchCard(strSearch);

                    if (paymentCard == null)
                    {
                        System.out.println("Card not found.");
                    }
                    else
                    {
                        System.out.println("Enter payment amount:");
    
                        // Error trap for payment amount
                        bolError = true;
                        while (bolError)
                        {
                            try
                            {
                                dblAmount = Double.parseDouble(input.nextLine());
    
                                if (dblAmount > 0 && dblAmount <= paymentCard.getCurrentBalance())
                                {
                                    bolError = false;
                                }
                                else
                                {
                                    System.out.println("Payment must be greater than 0 and cannot exceed the current balance. Try again:");
                                }
                            }
                            catch (NumberFormatException e)
                            {
                                System.out.println("Invalid amount. Enter a number:");
                            }
                        }
    
                        System.out.println("Enter payment date:");

                        bolError = true;
                        while (bolError)
                        {
                            strDate = input.nextLine();
                        
                            if (!strDate.equals(""))
                            {
                                bolError = false;
                            }
                            else
                            {
                                System.out.println("Date cannot be empty. Enter payment date:");
                            }
                        }
    
                        // Create transaction
                        Transaction t = new Transaction("Payment", dblAmount, strDate);
    
                        // Update current balance
                        paymentCard.setCurrentBalance(paymentCard.getCurrentBalance() - t.getAmount());
    
                        // Add payment to transaction history
                        paymentCard.addTransaction(t.getType(), Double.toString(t.getAmount()), t.getDate());
    
                        System.out.println("Recorded: " + t);
                    }
                    
                    System.out.println("Taking you back to menu....");
                    try {
                        // Pauses execution for 2 seconds (2000 milliseconds)
                        Thread.sleep(3000);
                    } catch (InterruptedException e) {
                        // Restore interrupted status
                        Thread.currentThread().interrupt();
                    }
    
                    System.out.println('\u000C');
                    break;
                    
                case 8:
                    // View transaction history
                    System.out.println("Enter bank name:");
                    strSearch = input.nextLine();

                    CreditCard historyCard = manager.searchCard(strSearch);
                    if (historyCard == null)
                    {
                        System.out.println("Card not found.");
                    }
                    else
                    {
                        historyCard.printTransaction(0);
                    }
                    
                    System.out.println("Taking you back to menu....");
                    try {
                        // Pauses execution for 2 seconds (2000 milliseconds)
                        Thread.sleep(3000);
                    } catch (InterruptedException e) {
                        // Restore interrupted status
                        Thread.currentThread().interrupt();
                    }
                    
                    // Clearing the screen after user input
                    System.out.println('\u000C');
                    break;
                            
                case 9:
                    // Save info
                    FileManager.saveCards(manager.getCards());
                    System.out.println("Information saved.");
                    System.out.println("Taking you back to menu....");
                    try {
                        // Pauses execution for 2 seconds (2000 milliseconds)
                        Thread.sleep(3000);
                    } catch (InterruptedException e) {
                        // Restore interrupted status
                        Thread.currentThread().interrupt();
                    }
                    System.out.println('\u000C');
                    break;

                case 10:
                    // Exit system
                    System.out.println("Thank you for using CreditTrack!");
                    break;
            } // Ends switch

        } while (bytChoice != 10); // Ends do-while loop

    } // Ends main method

} // Ends Main class


