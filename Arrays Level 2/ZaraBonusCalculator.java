import java.util.Scanner;

public class ZaraBonusCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int employeeCount = 10;
        
        double[] salaries = new double[employeeCount];
        double[] yearsOfService = new double[employeeCount];
        double[] bonuses = new double[employeeCount];
        double[] newSalaries = new double[employeeCount];
        
        double totalBonus = 0.0;
        double totalOldSalary = 0.0;
        double totalNewSalary = 0.0;
        
        // Taking input for salary and years of service for 10 employees
        for (int i = 0; i < employeeCount; i++) {
            System.out.println("Enter details for Employee " + (i + 1) + ":");
            
            System.out.print("Salary: ");
            double salary = input.nextDouble();
            if (salary <= 0) {
                System.out.println("Invalid salary! Salary must be greater than 0. Please enter again.");
                i--; // decrement index to retry for same employee
                continue;
            }
            
            System.out.print("Years of service: ");
            double years = input.nextDouble();
            if (years < 0) {
                System.out.println("Invalid years of service! It cannot be negative. Please enter again.");
                i--;
                continue;
            }
            
            salaries[i] = salary;
            yearsOfService[i] = years;
        }
        
        // Calculate bonus, new salary and totals
        for (int i = 0; i < employeeCount; i++) {
            double bonusPercent = (yearsOfService[i] > 5) ? 0.05 : 0.02;
            bonuses[i] = salaries[i] * bonusPercent;
            newSalaries[i] = salaries[i] + bonuses[i];
            
            totalBonus += bonuses[i];
            totalOldSalary += salaries[i];
            totalNewSalary += newSalaries[i];
        }
        
        // Print details
        System.out.println("\nEmployee Bonus and Salary Details:");
        for (int i = 0; i < employeeCount; i++) {
            System.out.printf("Employee %d: Old Salary = %.2f, Bonus = %.2f, New Salary = %.2f%n",
                              (i + 1), salaries[i], bonuses[i], newSalaries[i]);
        }
        
        System.out.printf("\nTotal Bonus Payout by Zara: INR %.2f%n", totalBonus);
        System.out.printf("Total Old Salary of all employees: INR %.2f%n", totalOldSalary);
        System.out.printf("Total New Salary of all employees: INR %.2f%n", totalNewSalary);
        
        input.close();
    }
}
