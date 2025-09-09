import java.util.Scanner;

public class StudentGrades2D {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Take input for number of students
        System.out.print("Enter number of students: ");
        int numberOfStudents = input.nextInt();

        // Create a 2D array to store marks in 3 subjects for each student
        int[][] marks = new int[numberOfStudents][3]; // 0 = Physics, 1 = Chemistry, 2 = Maths

        // Arrays for percentage and grade
        double[] percentages = new double[numberOfStudents];
        char[] grades = new char[numberOfStudents];

        // Take input for each student's marks
        for (int i = 0; i < numberOfStudents; i++) {
            System.out.println("\nEnter marks for Student " + (i + 1));

            for (int j = 0; j < 3; j++) {
                String subject = j == 0 ? "Physics" : (j == 1 ? "Chemistry" : "Maths");
                System.out.print("Enter marks for " + subject + " (0-100): ");
                int mark = input.nextInt();

                // Validate marks
                if (mark < 0 || mark > 100) {
                    System.out.println("Invalid input. Please enter a value between 0 and 100.");
                    j--; // repeat this subject input
                    continue;
                }

                marks[i][j] = mark;
            }

            // Calculate total and percentage
            int total = marks[i][0] + marks[i][1] + marks[i][2];
            percentages[i] = total / 3.0;

            // Assign grade based on percentage
            double perc = percentages[i];
            if (perc >= 90) grades[i] = 'A';
            else if (perc >= 80) grades[i] = 'B';
            else if (perc >= 70) grades[i] = 'C';
            else if (perc >= 60) grades[i] = 'D';
            else grades[i] = 'F';
        }

        // Display results
        System.out.println("\n----------------------------------------------------------");
        System.out.println("Student | Physics | Chemistry | Maths |  %   | Grade");
        System.out.println("----------------------------------------------------------");

        for (int i = 0; i < numberOfStudents; i++) {
            System.out.printf("   %d    |   %3d   |    %3d    |  %3d  | %.2f |   %c\n",
                    (i + 1),
                    marks[i][0],
                    marks[i][1],
                    marks[i][2],
                    percentages[i],
                    grades[i]);
        }

        input.close();
    }
}
