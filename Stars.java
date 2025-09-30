/**
 * This program gets the max width of a diamond from a user
 * then creates that diamond for the user to see
 * @author Felix Ponomarenko
 * @version v1.0
 * @since 9/29/2025
 */
import java.util.Scanner;
public class Stars{ 
    public static void main (String args[]){
        int width, line, spaces, stars;
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Please enter maximum width of the diamond: ");
        width = keyboard.nextInt();
        if (width%2 == 0)
            width++;
        ////top half section
        for (line = 1, spaces = width / 2; line <= 0.5 * width + 1; line++, spaces--){ 
            for (int i=1; i<= spaces; i++){
                System.out.print(" ");
            }
            for (stars=1; stars <= line*2-1; stars++){ 
                System.out.print("*");
            }
            System.out.println("");  
        }
        
        for (line = width / 2, spaces=1; line>0; line--, spaces++){  //lines start one less than largest line in top half, go down, based on width
            for (int i=1; i<= spaces; i++){
                System.out.print(" ");
            }
            for (stars=1; stars <= line*2-1; stars++){ 
                System.out.print("*");
            }
            System.out.println("");  
        }
    }  
} 