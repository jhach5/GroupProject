
/**
 * Write a description of class Class here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.ArrayList;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        int intChoice = 0;
        
        Scanner input = new Scanner(System.in);
        CreditCardManager manager = new CreditCardManager();
        
        ArrayList<CreditCard> arrSavedCards = FileManager.loadCards(); //loadCards should be done in onether method
        
        if (arrSavedCards != null)
        {
            for (int intI = 0; intI < arrSavedCards.size(); intI++)
            {
                manager.addCard(arrSavedCards.get(intI));//addCard should be done in an another method
            }//ciso
        }
        
        while (intChoice != 10)
        {
            System.out.println("\n=== CreditTrack Main Menu ===");
            System.out.println("1. Add a credit card");
            System.out.println("2. Remove a credit card");
            System.out.println("3. View all credit cards");
            System.out.println("4. Search for a credit card");
            System.out.println("5. Sort credit cards");
            System.out.println("6. Record a purchase");
            System.out.println("7. Make a payment");
            System.out.println("8. View transaction history");
            System.out.println("9. Save information");
            System.out.println("10. Exit");
            System.out.print("Enter your choice: ");

            intChoice = input.nextInt();
            input.nextLine(); 
        }
        
        switch (intChoice)
            {
                case 1:
                    // Add a credit card
                    System.out.println("Select Card Type: /n1. Regular  /n2. Rewards  /n3. Student");
                     int intCardType = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter Cardholder Name: ");
                    String strHolder = input.nextLine();

                    System.out.print("Enter Bank Name: ");
                    String strBank = input.nextLine();

                    System.out.print("Enter Credit Limit: ");
                    double dblLimit = input.nextDouble();

                    System.out.print("Enter Current Balance: ");
                    double dblBalance = input.nextDouble();

                    System.out.print("Enter Interest Rate (%): ");
                    double dblRate = input.nextDouble();
                    input.nextLine();

                    if (intCardType == 2)
                    {
                        System.out.print("Enter Reward Rate (e.g., 0.02 for 2%): ");
                        double dblRewardRate = input.nextDouble();
                        input.nextLine();

                        RewardsCard rewardsCard = new RewardsCard(strHolder, strBank, dblLimit, dblBalance, dblRate, dblRewardRate); //it needs the RewardsCard constructor
                        manager.addCard(rewardsCard);//addCard should be done in method CreditCard
                        System.out.println("Rewards Card added.");
                    }
                    else if (intCardType == 3)
                    {
                        if (dblLimit > CreditCard.MAX_STUDENT_LIMIT) //constant in CreditCard
                        {
                            System.out.println("Limit adjusted to max student limit: $" + CreditCard.MAX_STUDENT_LIMIT);
                            dblLimit = CreditCard.MAX_STUDENT_LIMIT;
                        }
                        System.out.print("Enter School Name: ");
                        String strSchool = input.nextLine();

                        System.out.print("Enter Graduation Year: ");
                        int intGradYear = input.nextInt();
                        input.nextLine();

                        StudentCard studentCard = new StudentCard(strHolder, strBank, dblLimit, dblBalance, dblRate, strSchool, intGradYear);
                        manager.addCard(studentCard);
                        System.out.println("Student Card added.");
                        
                    }
        }
    
    }
}