import java.util.Scanner;
public class ArrayInputSum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double[] numbers = new double[10]; // array to store up to 10 numbers
        double total = 0.0;
        int index = 0;

        // Input loop
        while (true) {
            System.out.print("Enter a number (0 or negative to stop): ");
            double value = input.nextDouble();

            if (value <= 0) {
                break; // Stop if user enters 0 or negative number
            }
            if (index == 10) {
                System.out.println("Maximum of 10 numbers reached.");
                break;
            }
          numbers[index] = value;
            index++;
        }

        // Sum and display all values
        System.out.println("\nNumbers entered:");
        for (int i = 0; i < index; i++) {
            System.out.println(numbers[i]);
            total += numbers[i];
        }
      System.out.println("Sum of all numbers: " + total);

        input.close();
    }
}