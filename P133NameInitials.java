/**
Program: P131EmailAddressParser
 Function: Receives an email address as input and parses the account name, server name, and domain type from it.
 Assignment by: Mihai Boicu
 Author: Kelvin Ngeno on September 6, 2025
 */

 import java.util.Scanner;

 public class P133NameInitials {
     public static void main(String[] args) {
         //Program header
         System.out.println("Program: P133NameInitials");
         System.out.println("Author: Kelvin Ngeno");
         System.out.println("Date: September 06, 2025");
 
         //Read a name from the keyboard in the format FIRSTNAME LASTNAME
         Scanner scanner = new Scanner(System.in);
         System.out.print("Enter a name with format FIRSTNAME LASTNAME: ");
         String firstName = scanner.next();
         String lastName = scanner.next();
         scanner.close();
 
         // Compute the first name and last name initials
         char firstInitial = firstName.charAt(0);
         char lastInitial = lastName.charAt(0);
 
         // Compute the full name initials (e.g., JD) and name abbreviation (e.g., J.D.)
         String initials = "" + firstInitial + lastInitial;
         String abbreviation = firstInitial + "." + lastInitial + ".";
 
         // Print all results
         System.out.println("First name: " + firstName);
         System.out.println("Last name: " + lastName);
         System.out.println("First name initial: " + firstInitial);
         System.out.println("Last name initial: " + lastInitial);
         System.out.println("Name initials: " + initials);
         System.out.println("Name abbreviation: " + abbreviation);
     }
 }