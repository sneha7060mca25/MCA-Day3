import java.util.Scanner;

public class StudentGrades {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Ask for the number of students
        System.out.print("Enter number of students: ");
        int numberOfStudents = input.nextInt();

        // Arrays to store marks, percentages, and grades
        int[][] marks = new int[numberOfStudents][3]; // 0=Physics, 1=Chemistry, 2=Maths
        double[] percentages = new double[numberOfStudents];
        char[] grades = new char[numberOfStudents];

        for (int i = 0; i < numberOfStudents; i++) {
            System.out.println("\nEnter marks for Student " + (i + 1));

            for (int j = 0; j < 3; j++) {
                String subject = j == 0 ? "Physics" : j == 1 ? "Chemistry" : "Maths";
                System.out.print("Enter marks for " + subject + " (0-100): ");
                int mark = input.nextInt();

                // Validation
                if (mark < 0 || mark > 100) {
                    System.out.println("Invalid mark. Please enter a value between 0 and 100.");
                    j--; // Repeat input for this subject
                    continue;
                }

                marks[i][j] = mark;
            }

            // Calculate percentage
            int total = marks[i][0] + marks[i][1] + marks[i][2];
            percentages[i] = total / 3.0;

            // Determine grade
            double perc = percentages[i];
            if (perc >= 90) grades[i] = 'A';
            else if (perc >= 80) grades[i] = 'B';
            else if (perc >= 70) grades[i] = 'C';
            else if (perc >= 60) grades[i] = 'D';
            else grades[i] = 'F';
        }

        // Display the result
        System.out.println("\n-----------------------------------------------------");
        System.out.println("Student | Physics | Chemistry | Maths | % | Grade");
        System.out.println("-----------------------------------------------------");

        for (int i = 0; i < numberOfStudents; i++) {
            System.out.printf("   %d    |   %3d   |    %3d    |  %3d  | %.2f |   %c\n",
                (i + 1), marks[i][0], marks[i][1], marks[i][2], percentages[i], grades[i]);
        }

        input.close();
    }
}
