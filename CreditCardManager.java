/**
 * Write a description of class hello here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.ArrayList; // Needed for the list of cards

// Author: Kathiron Logeesan (written with help from Claude)
// Manages the collection of credit cards: add, remove, search and sort
public class CreditCardManager {

    private ArrayList<CreditCard> arrCards = new ArrayList<CreditCard>(); // Stores all the cards

    // Adds a card to the list
    public void addCard(CreditCard crdCard) { // Start of the addCard method
        if (crdCard != null) { // Only add a card that exists
            arrCards.add(crdCard); // Put the card at the end of the list
        } // End of block
    } // End of method

    // Removes the first card with a matching bank name
    public boolean removeCard(String strBankName) { // Start of the removeCard method
        for (int intIndex = 0; intIndex < arrCards.size(); intIndex++) { // Check each card
            if (arrCards.get(intIndex).getBankName().equalsIgnoreCase(strBankName.trim())) { // Compare bank names
                arrCards.remove(intIndex); // Remove the matching card
                return true; // A card was removed
            } // End of block
        } // End of block
        return false; // No card matched
    } // End of method

    // Sequential search by bank name or cardholder name
    public CreditCard searchCard(String strSearchTerm) { // Start of the searchCard method
        String strTerm = strSearchTerm.trim(); // Remove extra spaces
        for (CreditCard crdCard : arrCards) { // Check each card
            if (crdCard.getBankName().equalsIgnoreCase(strTerm)
                    || crdCard.getCardholderName().equalsIgnoreCase(strTerm)) { // Compare both names
                return crdCard; // Return the first match
            } // End of block
        } // End of block
        return null; // No card matched
    } // End of method

    // Insertion sort by current balance, lowest to highest
    public void sortCards() { // Start of the sortCards method
        for (int intIndex = 1; intIndex < arrCards.size(); intIndex++) { // Start at the second card
            CreditCard crdCurrent = arrCards.get(intIndex); // Card being inserted
            int intPrevious = intIndex - 1; // Index of the card before it
            while (intPrevious >= 0 && arrCards.get(intPrevious).getCurrentBalance() > crdCurrent.getCurrentBalance()) { // Larger balance
                arrCards.set(intPrevious + 1, arrCards.get(intPrevious)); // Shift it to the right
                intPrevious--; // Move left
            } // End of block
            arrCards.set(intPrevious + 1, crdCurrent); // Insert the card
        } // End of block
    } // End of method

    // Insertion sort by credit limit, lowest to highest
    public void sortCardsByLimit() { // Start of the sortCardsByLimit method
        for (int intIndex = 1; intIndex < arrCards.size(); intIndex++) { // Start at the second card
            CreditCard crdCurrent = arrCards.get(intIndex); // Card being inserted
            int intPrevious = intIndex - 1; // Index of the card before it
            while (intPrevious >= 0 && arrCards.get(intPrevious).getCreditLimit() > crdCurrent.getCreditLimit()) { // Larger limit
                arrCards.set(intPrevious + 1, arrCards.get(intPrevious)); // Shift it to the right
                intPrevious--; // Move left
            } // End of block
            arrCards.set(intPrevious + 1, crdCurrent); // Insert the card
        } // End of block
    } // End of method

    // Gives Main and FileManager the list of cards
    public ArrayList<CreditCard> getCards() { // Start of the getCards method
        return arrCards; // Return the list
    } // End of method

    // Replaces the list with the cards loaded from the file
    public void setCards(ArrayList<CreditCard> arrLoadedCards) { // Start of the setCards method
        arrCards = arrLoadedCards; // Store the loaded list
    } // End of method
} // End of class