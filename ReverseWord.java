/**
 * This program takes a series of words inputted by the user and
 * tests to see if they are the same word with the first letter
 * at the beginning of the word as well as at the end of it
 * @author Felix Ponomarenko
 * @version v1.0
 * @since 9/28/2025
 */
import java.util.Scanner;
public class ReverseWord{
    public static void main (String[] args){
        String word, remaining, combined, flipped;
        char firstLetter;

        Scanner keyboard = new Scanner(System.in);
        do{
            System.out.print("Please enter words to see if they're reversible.\n Make sure the last word is quit:\n");
            word = keyboard.next().toLowerCase();

            while (!word.equals("quit")) {
                firstLetter = word.charAt(0);
                remaining = word.substring(1);
                combined = remaining + firstLetter;
                flipped="";
                for(int i = combined.length() - 1; i >= 0; i--) 
                    flipped += combined.charAt(i);
                if (word.equals(flipped))
                    System.out.println(word + " works.");
                else
                    System.out.println(word + " does not work.");
                word = keyboard.next().toLowerCase();
            } 
            System.out.print("Do you want to create a new list? \nIf so please type yes. ");
        }
        while (keyboard.next().equalsIgnoreCase("yes"));
    }
}