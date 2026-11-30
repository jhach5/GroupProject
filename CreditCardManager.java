
/**
 * Write a description of class hello here.
 *
 * @author (Kathiron)
 * @version (a version number or a date)
 */
import java.util.ArrayList; 

public class CreditCardManager extends CreditCard
{
    
    
    private ArrayList<CreditCard> arrCards = new ArrayList<CreditCard>(); // Stores all the cards

    // Adds a card to the list
    public void addCard(CreditCard card) 
    {
        if (card != null) 
        { // Only add a card that exists
            arrCards.add(card); // Put the card at the end of the list
        }
    }
    
    // Removes the first card with a matching bank name
    public boolean removeCard(String strBankName)
    {
        for (int i = 0; i < arrCards.size(); i++) 
        { // Check each card
            
            if (arrCards.get(i).getBankName().equalsIgnoreCase(strBankName))
            { // Compare bank names
                arrCards.remove(i); // Remove the matching card
                
                return true; // A card was removed
            }
        }
        return false; // No card matched
    }
    
     // Sequential search by bank name or cardholder name
    public CreditCard searchCard(String strSearchTerm) 
    {
        
        for (CreditCard card : arrCards) 
        { // Check each card
            if (card.getBankName().equalsIgnoreCase(strTerm) || card.getCardholderName().equalsIgnoreCase(strTerm))
            
            { // Compare both names
                return card; // Return the first match
            }
        }
        return null; // No card matched
    }
}
