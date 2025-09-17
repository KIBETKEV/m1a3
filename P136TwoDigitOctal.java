/*
Program: P131EmailAddressParser
 Function: Receives an email address as input and parses the account name, server name, and domain type from it.
 Assignment by: Mihai Boicu
 Author: Kelvin Ngeno on September 6, 2025
 */

 import java.util.Scanner;

 public class P136TwoDigitOctal {
 
     public static void main(String[] args) {
         // Display header information
         System.out.println("Program: P136TwoDigitOctal");
         System.out.println("Author: Kelvin Ngeno");
         System.out.println("Date: September 6, 2025\n");
 
         // Prompt user for input
         System.out.print("Enter a two-digit octal number (00 to 77): ");
         Scanner scanner = new Scanner(System.in);
         String octal = scanner.next();  
         scanner.close();
 
         // Get the first and second octal digits
         char d1 = octal.charAt(0);  // first digit
         char d0 = octal.charAt(1);  // second digit
 
         // Convert characters to numeric values
         int vd1 = d1 - '0';
         int vd0 = d0 - '0';
 
         // Compute decimal value
         int decimalValue = vd1 * 8 + vd0;
 
         // Output details
         System.out.println("Octal entered: " + octal);
         System.out.println("1st digit: " + d1 + " (value = " + vd1 + ")");
         System.out.println("2nd digit: " + d0 + " (value = " + vd0 + ")");
         System.out.println("Decimal value = " + decimalValue);
     }
 }