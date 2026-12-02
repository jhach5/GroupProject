/**
 * Description: This class will save credit cards to a file, load previously saved
 * credit cards and handle all file exceptions
 *
 * @author (Alina Rehman)
 * @version (Nov 30, 2026)
 */
//import IO java library to be able filereader
import java.io.*;
//import Scanner class for input
import java.util.*;

public class FileManager
{
    public static void saveCards(ArrayList<CreditCard> cards)
    {
         try
         {
             //declare a var of type objectOutputStream
             ObjectOutputStream out;
             
             //build the objectoutput strem and connect it to file
             //use .dat to save arraylist directrly instead od writting
             // each peice of info separatley
             out= new ObjectOutputStream(new FileOutputStream("creditCards.dat"));
             
             //write the arraylist of credit cards to the file
             //writeObject saves the entire ArrayList into the file
             out.writeObject(cards);
             
             //close the objectOutputStream
             out.close();
         }
         catch (FileNotFoundException e)
         {
             System.out.println("Error: Cannot open file for writing");
         }
         catch (IOException e)
         {
             System.out.println("Error: Cannot write to file");
         }
    }
    
    //create a method that will load the cards
    public static ArrayList<CreditCard> loadCards()
    {
        //declare a var of type arraylist to store all the credit cards
        ArrayList<CreditCard> cards;
        
        //declare a var of tyoe object input strem
        //this will connect to the dile and read the saved info
        ObjectInputStream in;
        
        try
        {
            //build the objectInputStream adn connect it to the file
            in= new ObjectInputStream(new FileInputStream("creditCards.dat"));
            
            //read the arraylist of credit cards from the fike
            //.readObject will return a general object type
            //im also using casting :)
            cards= (ArrayList<CreditCard>) in.readObject();
            
            //close the objectInputStream
            in.close();
            
            //return the arraylist of credit cards
            return cards;
    
        }
        catch (FileNotFoundException e)
        {
            System.out.println("Error: Cannot open file for reading");
            //retirn array so if no credit cards it just retunrs empty arratlist fro all
            return new ArrayList<CreditCard>();
        }
        catch (IOException e)
        {
            System.out.println("Error: Cannot read from file");
            return new ArrayList<CreditCard>();
        }
        catch (ClassNotFoundException e)
        {
            System.out.println("Error: Class not found");
            return new ArrayList<CreditCard>();
        }    
    }
}
    