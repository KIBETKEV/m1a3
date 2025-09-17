/**
Program: P131EmailAddressParser
 Function: Receives an email address as input and parses the account name, server name, and domain type from it.
 Assignment by: Mihai Boicu
 Author: Kelvin Ngeno on September 6, 2025
 */

 import java.util.Scanner;
 
 public class P131EmailAddressParser {
     public static void main(String[] args) {
         // Name and Program
         System.out.println("Program: P131EmailAddressParser");
         System.out.println("Author: Kelvin Ngeno");
         System.out.println("Date: September 6, 2025");
 
         // Get input email address from the user
         System.out.print("Enter an email (account@server.domain): ");
         Scanner scanner = new Scanner(System.in);
         String email = scanner.nextLine();
         scanner.close(); // Close the scanner after reading input
 
         // Find index positions to split the email
         int accountEndIndex = email.indexOf('@'); // index of '@'
         int serverEndIndex = email.lastIndexOf('.'); // index of '.'
 
         // Extract parts of the email address
         String account = email.substring(0, accountEndIndex); // part before '@'
         String server = email.substring(accountEndIndex + 1, serverEndIndex); // between '@' and '.'
         String domain = email.substring(serverEndIndex + 1); // part after '.'
 
         // Display all extracted parts
         System.out.println("Email: " + email);
         System.out.println("@ index: " + accountEndIndex);
         System.out.println(". index: " + serverEndIndex);
         System.out.println("Account: " + account);
         System.out.println("Server: " + server);
         System.out.println("Domain type: " + domain);
     }
 }