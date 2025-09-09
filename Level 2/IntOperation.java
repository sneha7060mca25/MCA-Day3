import java.util.Scanner;

public class IntOperation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Take inputs a, b, c
        System.out.print("Enter integer a: ");
        int a = input.nextInt();

        System.out.print("Enter integer b: ");
        int b = input.nextInt();

        System.out.print("Enter integer c: ");
        int c = input.nextInt();

        // Compute operations
        int op1 = a + b * c;  // multiplication before addition
        int op2 = a * b + c;  // multiplication before addition
        int op3 = c + a / b;  // division before addition
        int op4 = a % b + c;  // modulus before addition

        // Print the results
        System.out.println("The results of Int Operations are " + op1 + ", " + op2 + ", " + op3 + ", and " + op4);

        input.close();
    }
}