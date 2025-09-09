import java.util.Scanner;
public class MeanHeightCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Create an array to store heights of 11 players
        double[] heights = new double[11];
        double sum = 0.0;

        // Get height input from the user
        System.out.println("Enter the height (in cm) of 11 football players:");

        for (int i = 0; i < heights.length; i++) {
            System.out.print("Player " + (i + 1) + ": ");
            heights[i] = input.nextDouble();
            sum += heights[i];  // Add each height to sum
        }

        // Calculate mean height
        double mean = sum / heights.length;

        // Display the mean height
        System.out.println("\nThe mean height of the football team is: " + mean + " cm");

        input.close();
    }
}