/** 
 * This program takes a temperature, Celsius or Fahrenheit and converts
 * it to the other of the two
 * @author Felix Ponomarenko
 * @version v1.0
 * @since 9/28/2025
 */
import java.util.Scanner;
public class Temperature{  
    public static void main (String[] args){
        int inputTemp;
        double output;
        char inputUnit;
        Scanner keyboard = new Scanner(System.in);

        do{  ////create working program and then put in do-while
            System.out.print("Enter a number followed by a space \nand a C or F: ");
            inputTemp = keyboard.nextInt();
            inputUnit = keyboard.next().toUpperCase().charAt(0);

            while (inputUnit != 'F' && inputUnit != 'C') {
                System.out.print("\nPlease enter a C or an F: ");
                inputUnit = keyboard.next().toUpperCase().charAt(0);
            }

            if (inputUnit == 'F') {
                output = (double)(inputTemp-32)*5/9;
                System.out.printf("%d%c converted to \nCelsius is: %.1f C",inputTemp, inputUnit, output);
            }

            else {
                output = (double)inputTemp*9/5+32;
                System.out.printf("%d %c converted to \nFahrenheit is: %.1f F", inputTemp, inputUnit, output);
            }

            System.out.print("\nWould you like to calculate another temperature?\n Answer yes if you would like to. ");
        }while (keyboard.next().equalsIgnoreCase("yes"));
    }
}