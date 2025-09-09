import java.util.Scanner;

public class Discountedfee {
    public static void main(String[] args) {
        // Create Scanner object to take user input
        Scanner input = new Scanner(System.in);

        // Take input for the student fee
        System.out.print("Enter the course fee (INR): ");
        double fee = input.nextDouble();

        // Take input for the discount percentage
        System.out.print("Enter the discount percentage: ");
        double discountPercent = input.nextDouble();

        // Calculate discount amount
        double discount = (fee * discountPercent) / 100;

        // Calculate final discounted fee
        double finalFee = fee - discount;

        // Display the results
        System.out.println("The discount amount is INR " + discount + " and final discounted fee is INR " + finalFee);

        // Close Scanner
        input.close();
    }
}