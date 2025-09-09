import java.util.Scanner;

public class TriangleAreaConverter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Take input for base and height in cm
        System.out.print("Enter the base of the triangle (cm): ");
        double base = input.nextDouble();

        System.out.print("Enter the height of the triangle (cm): ");
        double height = input.nextDouble();

        // Calculate area in square centimeters
        double areaCm2 = 0.5 * base * height;

        // Convert area from square centimeters to square inches
        // (1 inch = 2.54 cm) => 1 sq inch = (2.54)^2 sq cm
        double areaIn2 = areaCm2 / (2.54 * 2.54);

        // Print the result
        System.out.println("The Area of the triangle in sq in is " + areaIn2 + " and sq cm is " + areaCm2);

        input.close();
    }
}