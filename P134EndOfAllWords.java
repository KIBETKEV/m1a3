/*
Program: P131EmailAddressParser
 Function: Receives an email address as input and parses the account name, server name, and domain type from it.
 Assignment by: Mihai Boicu
 Author: Kelvin Ngeno on September 6, 2025
 */


 import java.util.Scanner;

 public class P134EndOfAllWords {
     public static void main(String[] args) {
         // Program title, author, and date
         System.out.println("Program: P134EndOfAllWords");
         System.out.println("Author: Kelvin Ngeno");
         System.out.println("Date: September 6, 2025");
 
         // Create Scanner for user input
         Scanner scanner = new Scanner(System.in);
 
         // Prompt for five words
         System.out.print("Enter word 1: ");
         String word1 = scanner.next();
         System.out.print("Enter word 2: ");
         String word2 = scanner.next();
         System.out.print("Enter word 3: ");
         String word3 = scanner.next();
         System.out.print("Enter word 4: ");
         String word4 = scanner.next();
         System.out.print("Enter word 5: ");
         String word5 = scanner.next();
 
         scanner.close();
 
         // Extract last characters using charAt(length - 1)
         char end1 = word1.charAt(word1.length() - 1);
         char end2 = word2.charAt(word2.length() - 1);
         char end3 = word3.charAt(word3.length() - 1);
         char end4 = word4.charAt(word4.length() - 1);
         char end5 = word5.charAt(word5.length() - 1);
 
         // Create new word from last characters
         String finalWord = "" + end1 + end2 + end3 + end4 + end5;
 
         // Print the result
         System.out.println("The new word formed is: " + finalWord);
     }
 }