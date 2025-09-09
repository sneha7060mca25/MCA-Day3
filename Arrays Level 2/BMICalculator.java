import java.util.Scanner;

public class BMICalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get the number of persons
        System.out.print("Enter number of persons: ");
        int numPersons = input.nextInt();

        // Arrays to store data
        double[] weight = new double[numPersons];
        double[] height = new double[numPersons];
        double[] bmi = new double[numPersons];
        String[] status = new String[numPersons];

        // Input height and weight for each person
        for (int i = 0; i < numPersons; i++) {
            System.out.println("\nEnter details for person " + (i + 1) + ":");

            System.out.print("Height in meters: ");
            height[i] = input.nextDouble();

            System.out.print("Weight in kg: ");
            weight[i] = input.nextDouble();

            // Calculate BMI
            bmi[i] = weight[i] / (height[i] * height[i]);

            // Determine BMI status
            if (bmi[i] <= 18.4) {
                status[i] = "Underweight";
            } else if (bmi[i] <= 24.9) {
                status[i] = "Normal";
            } else if (bmi[i] <= 39.9) {
                status[i] = "Overweight";
            } else {
                status[i] = "Obese";
            }
        }

        // Display result
        System.out.println("\n----------------------------");
        System.out.println("Height | Weight |  BMI  | Status");
        System.out.println("----------------------------");

        for (int i = 0; i < numPersons; i++) {
            System.out.printf("%.2f m  | %.2f kg | %.2f | %s%n", height[i], weight[i], bmi[i], status[i]);
        }

        input.close();
    }
}