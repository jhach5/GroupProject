/** * Description:
 * Methods:
 * addCard() and removeCard(): Add or remove a card.
 * searchCard(): Sequential search by bank name or cardholder name.
 * sortCards(): Insertion sort by current balance.
 * sortCardsByLimit(): Insertion sort by credit limit.
 * getCards() and setCards(): Get or replace the list of cards.
 *
 * @author (Kathiron Logeesan)
 * @version (Nov, 30,2026)
 */

// Needed for the list of cards
import java.util.ArrayList;

public class CreditCardManager
{

    //searchCard(String searchTerm)
    //CreditCard Non-Static
    //sortCards() void Non-static
    //sortCardsByLimit() void  Non-Static


    // Stores all the cards
    private ArrayList<CreditCard> arrCards = new ArrayList<CreditCard>();

    // Adds a card to the list
    public void addCard(CreditCard crdCard)
    {
        // Only add a card that exists
        if (crdCard != null)
        {
            // Put the card at the end of the list
            arrCards.add(crdCard);
        }
    }

    // Removes the first card with a matching bank name
    public boolean removeCard(String strBankName)
    {
        // Check each card
        for (int intIndex = 0; intIndex < arrCards.size(); intIndex++)
        {
            // Compare bank names
            if (arrCards.get(intIndex).getBankName().equalsIgnoreCase(strBankName))
            {
                // Remove the matching card
                arrCards.remove(intIndex);
                // A card was removed
                return true;
            }
        }
        // No card matched
        return false;
    }

    // Sequential search by bank name or cardholder name
    public CreditCard searchCard(String strSearchTerm)
    {
        // Check each card
        for (int intIndex = 0; intIndex < arrCards.size(); intIndex++)
        {
            // Get the card at this position
            CreditCard crdCard = arrCards.get(intIndex);
            // Compare the search term with both names
            if (crdCard.getBankName().equalsIgnoreCase(strSearchTerm) || crdCard.getCardholderName().equalsIgnoreCase(strSearchTerm))
            {
                // Return the first match
                return crdCard;
            }
        }
        // No card matched
        return null;
    }

    // Insertion sort by current balance, lowest to highest
    public void sortCards()
    {
        // Start at the second card
        for (int intIndex = 1; intIndex < arrCards.size(); intIndex++)
        {
            // Card being inserted
            CreditCard crdCurrent = arrCards.get(intIndex);
            
            // Index of the card before it
            int intPrevious = intIndex - 1;
            // Larger balance
            while (intPrevious >= 0 && arrCards.get(intPrevious).getCurrentBalance() > crdCurrent.getCurrentBalance())
            {
                // Shift it to the right
                arrCards.set(intPrevious + 1, arrCards.get(intPrevious));
                // Move left
                intPrevious--;
            }
            // Insert the card
            arrCards.set(intPrevious + 1, crdCurrent);
        }
    }

    // Insertion sort by credit limit, lowest to highest
    public void sortCardsByLimit()
    {
        // Start at the second card
        for (int intIndex = 1; intIndex < arrCards.size(); intIndex++)
        {
            // Card being inserted
            CreditCard crdCurrent = arrCards.get(intIndex);
            // Index of the card before it
            int intPrevious = intIndex - 1;
            // Larger limit
            while (intPrevious >= 0 && arrCards.get(intPrevious).getCreditLimit() > crdCurrent.getCreditLimit())
            {
                // Shift it to the right
                arrCards.set(intPrevious + 1, arrCards.get(intPrevious));
                // Move left
                intPrevious--;
            }
            // Insert the card
            arrCards.set(intPrevious + 1, crdCurrent);
        }
    }

    // Gives Main and FileManager the list of cards
    public ArrayList<CreditCard> getCards()
    {
        // Return the list
        return arrCards;
    }

    // Replaces the list with the cards loaded from the file
    public void setCards(ArrayList<CreditCard> arrLoadedCards)
    {
        // Store the loaded list
        arrCards = arrLoadedCards;
    }
}