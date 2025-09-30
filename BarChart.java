/**
 * This program generates three random numbers and then creates
 * a bar chart using them
 * @author Felix Ponomarenko
 * @version v1.0
 * @since 9/29/2025
 */
import java.util.Random;
public class BarChart{ 
    public static void main (String[] args) {
        int first, second, third;
        
        Random numGen = new Random();
        first = numGen.nextInt(1000);
        second = numGen.nextInt(1000);
        third = numGen.nextInt(1000);
        System.out.println("Number 1 is: " + first + "\nNumber 2 is: " + second + "\nNumber 3 is: " + third + "\n");

        System.out.println("NUMBER BAR CHART");
    
        System.out.print("Number 1: ");
        if (first<100)
           System.out.print("<100 no stars.");
        else
            for (int i=1; i <= first/100; i++)
                System.out.print("*");
            
        System.out.println("");
        
        System.out.print("Number 2: ");
        if (second<100)
           System.out.print("<100 no stars.");
        else
            for (int i=1; i <= second/100; i++)
                System.out.print("*");
                
        System.out.println("");
                
        System.out.print("Number 3: ");
        if (third<100)
           System.out.print("<100 no stars.");
        else
            for (int i=1; i <= third/100; i++)
                System.out.print("*");
        
        System.out.println("");      
    }
}