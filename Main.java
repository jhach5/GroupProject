/**
 * Name: Daniele
 * Date: December 7, 2026
 * Class: Main
 * Description: 
 */
import java.util.ArrayList;
import java.util.Scanner;

public class Main
{
    private static Scanner input = new Scanner(System.in);
    private static CreditCardManager manager = new CreditCardManager(); // Class & constructor in CreditCardManager

    public static void main(String[] args)
    {
        ArrayList<CreditCard> arrSavedCards = FileManager.loadCards(); // Static method in FileManager
        if (arrSavedCards != null)
        {
            for (int intI = 0; intI < arrSavedCards.size(); intI++)
            {
                manager.addCard(arrSavedCards.get(intI)); // Method in CreditCardManager
            }
        }

        int intChoice = 0;

        while (intChoice != 10)
        {
            System.out.println(" CreditTrack Main Menu");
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

            switch (intChoice)
            {
                case 1:
                    System.out.println("\nSelect Card Type: 1. Regular  2. Rewards  3. Student");
                    int intCardType = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter Cardholder Name: ");
                    String strHolder = input.nextLine();

                    System.out.print("Enter Bank Name: ");
                    String strBank = input.nextLine();

                    System.out.print("Enter Credit Limit: ");
                    float fltLimit = input.nextFloat();

                    System.out.print("Enter Current Balance: ");
                    float fltBalance = input.nextFloat();

                    System.out.print("Enter Interest Rate (%): ");
                    float fltRate = input.nextFloat();
                    input.nextLine();

                    if (intCardType == 2)
                    {
                        System.out.print("Enter Reward Rate (e.g., 0.02 for 2%): ");
                        float fltRewardRate = input.nextFloat();
                        input.nextLine();

                        RewardsCard rewardsCard = new RewardsCard(strHolder, strBank, fltLimit, fltBalance, fltRate, fltRewardRate); // Class & constructor in RewardsCard
                        manager.addCard(rewardsCard); // Method in CreditCardManager.java
                        System.out.println("Rewards Card added.");
                    }
                    else if (intCardType == 3)
                    {
                        if (fltLimit > CreditCard.MAX_STUDENT_LIMIT) // Static constant in CreditCard.java
                        {
                            System.out.println("Limit adjusted to max student limit: $" + CreditCard.MAX_STUDENT_LIMIT); // Static constant in CreditCard.java
                            fltLimit = (float) CreditCard.MAX_STUDENT_LIMIT; // Static constant in CreditCard.java
                        }
                        System.out.print("Enter School Name: ");
                        String strSchool = input.nextLine();

                        StudentCard studentCard = new StudentCard(strHolder, strBank, fltLimit, fltBalance, fltRate, strSchool); // Class & constructor in StudentCard.java
                        manager.addCard(studentCard); // Method in CreditCardManager.java
                        System.out.println("Student Card added.");
                    }
                    else
                    {
                        CreditCard regularCard = new CreditCard(strHolder, strBank, fltLimit, fltBalance, fltRate); // Class & constructor in CreditCard.java
                        manager.addCard(regularCard); // Method in CreditCardManager.java
                        System.out.println("Credit Card added.");
                    }
                    break;

                case 2:
                    // Remove a credit card
                    System.out.print("Enter Bank Name to remove: ");
                    String strRemoveBank = input.nextLine();

                    if (manager.removeCard(strRemoveBank)) // Method in CreditCardManager.java
                    {
                        System.out.println("Card removed successfully.");
                    }
                    else
                    {
                        System.out.println("Card not found.");
                    }
                    break;

                case 3:
                    // View all credit cards
                    ArrayList<CreditCard> arrAllCards = manager.getCards(); // Getter for arrCards in CreditCardManager.java
                    if (arrAllCards.isEmpty())
                    {
                        System.out.println("No credit cards in the system.");
                    }
                    else
                    {
                        for (int intI = 0; intI < arrAllCards.size(); intI++)
                        {
                            CreditCard card = arrAllCards.get(intI); // Class type from CreditCard.java
                            System.out.println("\n--- Card #" + (intI + 1) + " ---");
                            System.out.println(card); // Overridden toString() in CreditCard / subclasses
                            System.out.println("Available Credit: $" + card.calculateAvailableCredit()); // Method in CreditCard.java
                            System.out.println("Credit Utilization: " + card.calculateUtilization() + "%"); // Method in CreditCard.java

                            if (card.calculateUtilization() > CreditCard.HIGH_UTILIZATION_LIMIT) // Static constant in CreditCard.java
                            {
                                System.out.println("WARNING: High credit utilization!");
                            }
                        }
                    }
                    break;

                case 4:
                    // Search for a credit card
                    System.out.print("Enter Bank Name or Cardholder Name: ");
                    String strSearch = input.nextLine();

                    CreditCard foundCard = manager.searchCard(strSearch); // Method in CreditCardManager.java
                    if (foundCard != null)
                    {
                        System.out.println("\nCard Found:\n" + foundCard); // Overridden toString() in CreditCard / subclasses
                    }
                    else
                    {
                        System.out.println("Credit card not found.");
                    }
                    break;

                case 5:
                    // Sort credit cards
                    System.out.println("Sort by: 1. Current Balance  2. Credit Limit");
                    int intSortOption = input.nextInt();
                    input.nextLine();

                    if (intSortOption == 2)
                    {
                        manager.sortCardsByLimit(); // Method in CreditCardManager.java
                        System.out.println("Cards sorted by credit limit.");
                    }
                    else
                    {
                        manager.sortCards(); // Method in CreditCardManager.java
                        System.out.println("Cards sorted by current balance.");
                    }
                    break;

                case 6:
                    // Record a purchase
                    System.out.print("Enter Bank Name for purchase: ");
                    String strPurchaseBank = input.nextLine();

                    CreditCard purchaseCard = manager.searchCard(strPurchaseBank); // Method in CreditCardManager.java
                    if (purchaseCard != null)
                    {
                        System.out.print("Enter Purchase Amount: ");
                        float fltPurchase = input.nextFloat();
                        input.nextLine();

                        purchaseCard.addPurchase(fltPurchase); // Method in CreditCard.java (overridden in RewardsCard.java)
                        System.out.println("Purchase recorded.");
                    }
                    else
                    {
                        System.out.println("Credit card not found.");
                    }
                    break;

                case 7:
                    // Make a payment
                    System.out.print("Enter Bank Name for payment: ");
                    String strPaymentBank = input.nextLine();

                    CreditCard paymentCard = manager.searchCard(strPaymentBank); // Method in CreditCardManager.java
                    if (paymentCard != null)
                    {
                        System.out.print("Enter Payment Amount: ");
                        float fltPayment = input.nextFloat();
                        input.nextLine();

                        paymentCard.makePayment(fltPayment); // Method in CreditCard.java
                        System.out.println("Payment recorded.");
                    }
                    else
                    {
                        System.out.println("Credit card not found.");
                    }
                    break;

                case 8:
                    // View transaction history
                    System.out.print("Enter Bank Name to view history: ");
                    String strHistoryBank = input.nextLine();

                    CreditCard historyCard = manager.searchCard(strHistoryBank); // Method in CreditCardManager.java
                    if (historyCard != null)
                    {
                        System.out.println("\n--- Transaction History ---");
                        historyCard.printTransactionRecursion(0); // Recursive method in CreditCard.java
                    }
                    else
                    {
                        System.out.println("Credit card not found.");
                    }
                    break;

                case 9:
                    // Save information
                    FileManager.saveCards(manager.getCards()); // Static method in FileManager.java + getter in CreditCardManager.java
                    System.out.println("Information saved successfully.");
                    break;

                case 10:
                    // Save cards when exiting
                    FileManager.saveCards(manager.getCards()); // Static method in FileManager.java + getter in CreditCardManager.java
                    System.out.println("Cards saved. Exiting CreditTrack...");
                    break;

                default:
                    System.out.println("Invalid choice. Please select an option between 1 and 10.");
                    break;
            }
        }

        input.close();
    }
}