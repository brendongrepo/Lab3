import java.util.Scanner;

 /**
  * ValidDate:
  * 1) Asks the user to enter a date in mm/dd/yyyy format.
  * 2) Separates the input into month, day, and year values.
  * 3) Checks that the month is between 1 and 12.
  * 4) Checks that the day is valid for the given month.
  * 5) Handles February separately, accounting for leap year.
  * 6) Display whether the date is valid or invalid.
  * 7) If invalid, explains why.
  * 
  * @author Brendon Grepo, bgrepo@student.sdccd.edu
  * @version v1.0
  * @since 9/21/2025
  */

 public class ValidDate { 
     public static void main (String[] args){
         int month, day, year;
         String temp, output;
         Scanner keyboard = new Scanner(System.in);
         keyboard.useDelimiter("/");

         output = "";
         System.out.print("Enter a date in mm/dd/yyyy format: ");
         month = keyboard.nextInt();
         day = keyboard.nextInt();
         temp = keyboard.nextLine().substring(1); 
         year = Integer.parseInt(temp);

         boolean isValid = false;
         
         ////Create if-else if to look for when:
         ////Section 1, day is less than 1
         if (day < 1)
             output = "Cannot have less than 1 day in a month.";
 
         ////Section 2, day is larger than 31
         else if (day > 31)
             output = "Cannot have more than 31 days in any month.";
 
         ////Section 3, btw 1 and 31 days, can use a switch that evaluates months with intentional bleed through
         else{  
             switch(month){
                 ////Cases for all 31 day months
                 case 1:
                 case 3:
                 case 5:
                 case 7:
                 case 8:
                 case 10:
                 case 12:
                         isValid = true;
                         break;
                 
                 ////Cases for all 30 day months
                 case 4: 
                 case 6: 
                 case 9: 
                 case 11: 
                         if(day <= 30)
                             isValid = true;
                         else
                             output = "Cannot have 31 days in this month.";
                         break;
                     
                 ////This is February
                 case 2: 
                         boolean isLeapYear = false;
                         if(year%400==0 || (year%4==0&&!(year%100==0)))  ////Carefully look at || and && combo
                             isLeapYear = true;
                             if (isLeapYear){ ////use isLeapYear flag
                                 if(day <= 29)
                                     isValid = true;
                                 else
                                     output = "Cannot have 30 or more days in a leap year.";
                             }
                             else{  ////non-leap year
                                 if(day <= 28)
                                     isValid = true;
                                 else
                                     output = "Cannot have 29 or more days in a non-leap year.";
                             }
                         break; ////end case 2:
                 
                 default:
                     output = "Months must be 1 to 12.";
             }////End of switch
         }////End of else section for multibranch if-else if
         
         //// Output section using isValid flag
         if (isValid) ////if isValid is true statement below will run
             System.out.println(month + "/" + day + "/" + year + " is a valid date.");
         else
             System.out.println(month + "/" + day + "/" + year + " is not a valid date. " + output);
     }////end main
 }////end class