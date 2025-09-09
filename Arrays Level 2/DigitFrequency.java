import java.util.Scanner;

public class DigitFrequency {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Step 1: Take input from the user
        System.out.print("Enter a number: ");
        long number = input.nextLong();

        // Step 2: Convert negative to positive
        if (number < 0) {
            number = -number;
        }

        // Step 3: Create a frequency array for digits 0–9
        int[] frequency = new int[10];

        // Step 4: Extract digits and count frequency
        if (number == 0) {
            frequency[0] = 1; // Special case for 0
        } else {
            while (number != 0) {
                int digit = (int)(number % 10); // Get last digit
                frequency[digit]++;             // Increment frequency
                number /= 10;                   // Remove last digit
            }
        }

        // Step 5: Display frequency of each digit
        System.out.println("\nDigit Frequencies:");
        for (int i = 0; i < 10; i++) {
            if (frequency[i] > 0) {
                System.out.println("Digit " + i + " appears " + frequency[i] + " time(s)");
            }
        }

        input.close();
    }
}
