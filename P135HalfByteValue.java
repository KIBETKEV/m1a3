/*
Program: P131EmailAddressParser
 Function: Receives an email address as input and parses the account name, server name, and domain type from it.
 Assignment by: Mihai Boicu
 Author: Kelvin Ngeno on September 6, 2025
 */

 import java.util.Scanner;

 public class P135HalfByteValue {
     public static void main(String[] args) {
         // Print header
         System.out.println("Program: P135HalfByteValue");
         System.out.println("Author: Kelvin Ngeno");
         System.out.println("Date: September 6, 2025\n");
 
         // Prompt user to enter 4 binary digits
         System.out.print("Enter a half-byte (BBBB): ");
         Scanner scanner = new Scanner(System.in);
         String halfbyte = scanner.next();
         scanner.close();
 
         // Extract each digit from the string
         char d3 = halfbyte.charAt(0);  // Most significant bit (MSB)
         char d2 = halfbyte.charAt(1);
         char d1 = halfbyte.charAt(2);
         char d0 = halfbyte.charAt(3);  // Least significant bit (LSB)
 
         // Convert each binary character to integer (subtract ASCII value of '0')
         int vd3 = d3 - '0';  // 8's place
         int vd2 = d2 - '0';  // 4's place
         int vd1 = d1 - '0';  // 2's place
         int vd0 = d0 - '0';  // 1's place
 
         // Calculate decimal value of binary input
         int value = vd3 * 8 + vd2 * 4 + vd1 * 2 + vd0;
 
         // Print breakdown
         System.out.println("Half-byte entered: " + halfbyte);
         System.out.println("Binary bits: " + d3 + " " + d2 + " " + d1 + " " + d0);
         System.out.println("Decimal value = " + value);
     }
 }

 