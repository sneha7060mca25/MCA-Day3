import java.util.Scanner;
public class VotingEligibilityCheck {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] ages = new int[10];  // Array to store ages of 10 students

        // Taking input for ages
        for (int i = 0; i < ages.length; i++) {
            System.out.print("Enter age of student " + (i + 1) + ": ");
            ages[i] = input.nextInt();
        }

        // Checking eligibility
        for (int i = 0; i < ages.length; i++) {
            int age = ages[i];
            if (age < 0) {
                System.out.println("Student " + (i + 1) + ": Invalid age");
            } else if (age >= 18) {
                System.out.println("Student " + (i + 1) + ": The student with the age " + age + " can vote.");
            } else {
                System.out.println("Student " + (i + 1) + ": The student with the age " + age + " cannot vote.");
            }
        }

        input.close();
    }
}