import java.util.Scanner;

public class BMICalculator2D {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Take number of persons
        System.out.print("Enter number of persons: ");
        int number = input.nextInt();

        // Multi-dimensional array: personData[row][0] = height, [1] = weight, [2] = BMI
        double[][] personData = new double[number][3];
        String[] weightStatus = new String[number];

        // Input loop
        for (int i = 0; i < number; i++) {
            System.out.println("\nEnter details for person " + (i + 1));

            // Input height with validation
            double height;
            do {
                System.out.print("Enter height in meters (positive value): ");
                height = input.nextDouble();
                if (height <= 0) {
                    System.out.println("Height must be positive. Try again.");
                }
            } while (height <= 0);

            // Input weight with validation
            double weight;
            do {
                System.out.print("Enter weight in kg (positive value): ");
                weight = input.nextDouble();
                if (weight <= 0) {
                    System.out.println("Weight must be positive. Try again.");
                }
            } while (weight <= 0);

            // Store height and weight
            personData[i][0] = height;
            personData[i][1] = weight;

            // Calculate and store BMI
            double bmi = weight / (height * height);
            personData[i][2] = bmi;

            // Determine weight status
            if (bmi <= 18.4) {
                weightStatus[i] = "Underweight";
            } else if (bmi <= 24.9) {
                weightStatus[i] = "Normal";
            } else if (bmi <= 39.9) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        // Output result
        System.out.println("\n------------------------------------------");
        System.out.println("Person | Height (m) | Weight (kg) |  BMI  | Status");
        System.out.println("------------------------------------------");

        for (int i = 0; i < number; i++) {
            System.out.printf("  %d    |   %.2f     |   %.2f     | %.2f | %s%n",
                (i + 1), personData[i][0], personData[i][1], personData[i][2], weightStatus[i]);
        }

        input.close();
    }
}
