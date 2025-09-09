import java.util.Scanner;
public class DoubleOpt {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Take inputs a, b, c as doubles
        System.out.print("Enter double value a: ");
        double a = input.nextDouble();

        System.out.print("Enter double value b: ");
        double b = input.nextDouble();

        System.out.print("Enter double value c: ");
        double c = input.nextDouble();

        // Compute operations
        double op1 = a + b * c;  // multiplication before addition
        double op2 = a * b + c;  // multiplication before addition
        double op3 = c + a / b;  // division before addition
        double op4 = a % b + c;  // modulus before addition

        // Print the results
        System.out.println("The results of Double Operations are " + op1 + ", " + op2 + ", " + op3 + ", and " + op4);

        input.close();
    }
}