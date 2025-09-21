import java.util.Scanner;

/**
 * ProbChall_1:
 * 1) Asks the user to enter a number between 1 and 3.
 * 2) Converts the number to its Roman numeral equivalent.
 * 3) Displays the result.
 * 4) If the number entered is not 1-3, displays an error message.
 * 
 * @author Brendon Grepo, bgrepo@student.sdccd.edu
 * @version v1.0
 * @since 9/21/2025
 */
public class ProbChall_1 {
    public static void main (String[] args){
        int number;
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter a number from 1 to 3: ");
        number = keyboard.nextInt();
        
        switch(number){
            case 1:
                System.out.println("1 converted to Roman Numeral is I");
                break;
            ////Repeat for cases 2&3
            case 2:
                System.out.println("2 converted to Roman Numeral is II");
                break;
            case 3:
                System.out.println("3 converted to Roman Numeral is III");
                break;
            ////What can you use as a catch all if the user does not enter a number from 1->3
            default:
                System.out.println(number + " was not a valid number, must be btw 1->3");
                break;
        }
    }
}