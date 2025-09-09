import java.util.Scanner;

public class ReverseNumberUsingArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Take user input for the number
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Handle edge case if the number is 0
        if (number == 0) {
            System.out.println("Reversed number is: 0");
            return;
        }

        int temp = number;
        int digitCount = 0;

        // Step 1: Count the number of digits
        while (temp != 0) {
            digitCount++;
            temp /= 10;
        }

        // Step 2: Store digits in array
        int[] digits = new int[digitCount];
        temp = number;
        for (int i = 0; i < digitCount; i++) {
            digits[i] = temp % 10;
            temp /= 10;
        }

        // Step 3: Store digits in reverse array
        int[] reversedDigits = new int[digitCount];
        for (int i = 0; i < digitCount; i++) {
            reversedDigits[i] = digits[i];  // Already reversed from step above
        }

        // Step 4: Display reversed digits as number
        System.out.print("Reversed number is: ");
        for (int i = 0; i < digitCount; i++) {
            System.out.print(reversedDigits[i]);
        }

        input.close();
    }
}
