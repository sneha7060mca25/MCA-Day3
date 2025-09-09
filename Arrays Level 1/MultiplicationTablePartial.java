import java.util.Scanner;

public class MultiplicationTablePartial {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Take integer input from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Define an integer array to store results for 6 to 9 (4 values)
        int[] multiplicationResult = new int[4];

        // Calculate multiplication table from 6 to 9
        for (int i = 6; i <= 9; i++) {
            multiplicationResult[i - 6] = number * i;
        }

        // Display results
        System.out.println("\nMultiplication Table of " + number + " from 6 to 9:");
        for (int i = 0; i < multiplicationResult.length; i++) {
            int multiplier = i + 6;
            System.out.println(number + " * " + multiplier + " = " + multiplicationResult[i]);
        }

        input.close();
    }
}