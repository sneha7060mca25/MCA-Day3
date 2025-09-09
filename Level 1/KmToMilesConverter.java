import java.util.Scanner;

public class KmToMilesConverter {
    public static void main(String[] args) {
        // Declare variable to store kilometers
        double km;

        // Create Scanner object to take input from keyboard
        Scanner input = new Scanner(System.in);

        // Prompt the user for input
        System.out.print("Enter distance in kilometers: ");
        
        // Take input from user
        km = input.nextInt();

        // Convert kilometers to miles (1 mile = 1.6 km)
        double miles = km / 1.6;

        // Display the result
        System.out.println("The total miles is " + miles + " mile for the given " + km + " km");

        // Close the scanner
        input.close();
    }
}