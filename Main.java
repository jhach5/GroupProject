/**
 * Description:
 * main(): Loads the saved cards, creates the menu and handles the user's choices.
<<<<<<< HEAD
 *
=======
 * 
>>>>>>> ce2e9027cc2efe31f616f5b87fd10d753a1c872b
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
                            
                            //ceheck if balance is less then 0, check if balance is higher then the crediylimit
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
                    
                    //ask for intrest rate
                    System.out.println("Enter interest rate:");
                    
                    //error trap the interest rate
                    bolError = true;
                    while (bolError)
                    {
                        try
                        {
                            dblInterestRate = Double.parseDouble(input.nextLine());
                            //check if the intrest is greater than 0 or not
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
                    
                    //create an if sttamnet to see what card type user wants
                    if(bytType==1)
                    {
                        //create nthe credit card son
                        CreditCard crd= new CreditCard(strCardHolderName, strBankName, 
                        dblCreditLimit, dblCurrentBalance, dblInterestRate);
                        
                        //add the card to the manger arraylist
                        manager.addCard(crd);
                        
                        //output success message
                         System.out.println("Credit card successfully added!");
                         
                        // Sleep thread to clear screen after user selection 
                        
                    }
                    else if(bytType==2)
                    {
                        //ask user for rewards rate
                        System.out.println("Enter rewards rate");
                        dblRewardRate = Double.parseDouble(input.nextLine());
                        
                        
                    }
                    else if(bytType == 3)
                    {
                        //ask for school name
                        System.out.println("Enter school name:");
                        strSchoolName = input.nextLine();
                    
                        //create a student card
                        StudentCard crd = new StudentCard(strCardHolderName, strBankName,
                        dblCreditLimit, dblCurrentBalance, dblInterestRate, strSchoolName);
                    
                        //add card to manager
                        manager.addCard(crd);
                        
                        //output success method
                        System.out.println("Student card successfully added!");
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
                    //Clearing the screen after user input
                    System.out.println('\u000C');
                    break;
                    
                case 4: 
                    //will search for a credit card
                    System.out.println("Enter bank name to search:");
                    strSearch = input.nextLine();
                    CreditCard found = manager.searchCard(strSearch);
                    if (found != null)
                    {
                        System.out.println(found);
                        System.out.println("Available Credit: $" + found.calculateAvailableCredit());
                        System.out.println("Utilization: " + found.calculateUtilization() + "%");
                    }
                    else
                    {
                        System.out.println("Card not found.");
                    }
                    break;
                    
                case 5:
                    //sort credit cards
                    manager.sortCards();
                    System.out.println("Credit cards sorted by current balance.");
                    //Clearing the screen after user input
                    System.out.println('\u000C');
                    break;
                    
                case 6:
                    //will record a purcahse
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
                        fltAmount = Float.parseFloat(input.nextLine());
                        System.out.println("Enter date (YYYY-MM-DD):");
                        String strDate = input.nextLine();
                    }

                    Transaction t = new Transaction("Purchase", fltAmount, strDate);
                    purchaseCard.setCurrentBalance(purchaseCard.getCurrentBalance() + fltAmount);
                    //will record a purchase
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
                
                        //error trap the purchase amount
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
                
                        System.out.println("Enter date (YYYY-MM-DD):");
                        String strDate = input.nextLine();
                
                        Transaction t = new Transaction("Purchase", dblAmount, strDate);
                
                        purchaseCard.addPurchase(dblAmount, strDate);
                

                        System.out.println("Recorded: " + t);
                    }
                    //Clearing the screen after user input
                    System.out.println('\u000C');
                    break;
                    
                case 7:
                    //makes a payment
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
                        fltAmount = Float.parseFloat(input.nextLine());
                        System.out.println("Enter date (YYYY-MM-DD):");
                        String strDate = input.nextLine();
                    }

                    Transaction t = new Transaction("Payment", fltAmount, strDate);
                    paymentCard.setCurrentBalance(paymentCard.getCurrentBalance() - fltAmount);
                    if (paymentCard == null)
                    {
                        System.out.println("Card not found.");
                    }
                    else
                    {
                        System.out.println("Enter payment amount:");
                
                        //error trap the payment amount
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
                                    System.out.println("Payment must be greater than 0 and cannot exceed current balance. Try again:");
                                }
                            }
                            catch (Exception e)
                            {
                                System.out.println("Invalid input. Enter a number:");
                            }
                        }
                
                        System.out.println("Enter date (YYYY-MM-DD):");
                        String strDate = input.nextLine();
                
                        Transaction t = new Transaction("Payment", dblAmount, strDate);
                
                        paymentCard.makePayment(dblAmount, strDate);
                
                        System.out.println("Recorded: " + t);
                    }
                    //Clearing the screen after user input
                    System.out.println('\u000C');
                    break;
                    
                case 8:

                    //view transaction history 
                    System.out.println("Enter bank name:");
                    strSearch = input.nextLine();
                    CreditCard historyCard = manager.searchCard(strSearch);

                    if (historyCard == null)
                        {
                            System.out.println("Card not found.");
                        }
                        else
                        {
                            historyCard.printTransaction();
                            
                            

            
                            //view transaction history
                            System.out.println("Enter bank name:");
                            strSearch = input.nextLine();
                            CreditCard historyCard = manager.searchCard(strSearch);
                        
                            if (historyCard == null)
                            {
                                System.out.println("Card not found.");
                            }
                            else
                            {
                                historyCard.mainPrintTransaction();
                            }
                            //Clearing the screen after user input
                            System.out.println('\u000C');
                            break;
                            
                        case 9:
                            //save info
                            FileManager.saveCards(manager.getCards());
                            System.out.println("Information saved.");
                            //Clearing the screen after user input
                            System.out.println('\u000C');
                            break;
                            
                        case 10:
                            //will exit system
                            System.out.println("Thank you for using CreditTrack!");
                            //Clearing the screen after user input
                            System.out.println('\u000C');
                            break;
                    }
                }
    } while(bytChoice!=10);
}
}


