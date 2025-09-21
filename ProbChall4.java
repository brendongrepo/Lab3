import java.util.Scanner;

/**
 * ProbChall_4:
 * 1) Asks the user to enter three exam scores.
 * 2) Calculates the average of the three scores.
 * 3) Determines the letter grade based on the average.
 * 4) Displays the average and the letter grade to the user.
 * 
 * @author Brendon Grepo, bgrepo@student.sdccd.edu
 * @version v1.0
 * @since 9/21/2025
 */
public class ProbChall4
{
    public static void main (String[] args){
        int exam1, exam2, exam3;
        double average;
        char grade;    

        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter the first exam score: "); 
        exam1 = keyboard.nextInt();
        System.out.print("Enter the second exam score: "); 
        exam2 = keyboard.nextInt(); 
        System.out.print("Enter the third exam score: "); 
        exam3 = keyboard.nextInt();
        
        average = (exam1 + exam2 + exam3) / 3.0;

        if (average >= 90) 
            grade = 'A'; 
        else if (average >= 80) 
            grade = 'B'; 
        else if (average >= 70) 
            grade = 'C'; 
        else if (average >= 60) 
            grade = 'D'; 
        else 
            grade = 'F'; 

        ////console output
        System.out.printf("With an avg score of %.1f%n", average);
        System.out.printf("Your grade is: %c%n", grade);    
            
    }////end main
}////end class
