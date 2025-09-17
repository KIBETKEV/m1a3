/**
Program: P131EmailAddressParser
 Function: Receives an email address as input and parses the account name, server name, and domain type from it.
 Assignment by: Mihai Boicu
 Author: Kelvin Ngeno on September 6, 2025
 */


 import java.util.Scanner;
 
 public class P132PhoneNumberParser {
     public static void main(String[] args) {
         //Program and name details
         System.out.println("Program: P132PhoneNumberParser");
         System.out.println("Author: Kelvin Ngeno");
         System.out.println("Date: September 6, 2025");
 
         //Step 1: Get input phone number from the user
         Scanner scanner = new Scanner(System.in);
         System.out.print("Enter phone number (format: 999-999-9999): ");
         String phoneNumber = scanner.nextLine();
         scanner.close();
 
         //Step 2: Extract components based on fixed dash positions
         String areaCode = phoneNumber.substring(0, 3); // 1st three digits
         String localNumber = phoneNumber.substring(4); // skip first dash and get rest
 
         //Step 3: Display parsed results
         System.out.println("Full Number: " + phoneNumber);
         System.out.println("Area Code: " + areaCode);
         System.out.println("Local Number: " + localNumber);
     }
 }