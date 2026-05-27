import java.util.Scanner;

/*
 * Student Grade Calculator
 * ------------------------
 * Features:
 * 1. Dynamic subject input
 * 2. Total calculation
 * 3. Average percentage
 * 4. Grade calculation
 * 5. Pass/Fail status
 * 6. Highest and lowest marks
 * 7. Remarks system
 * 8. Multiple student support
 */

public class StudentGradeCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char continueProgram;

        System.out.println("========================================");
        System.out.println("      STUDENT GRADE CALCULATOR");
        System.out.println("========================================");

        do {

            // Student name
            System.out.print("\nEnter Student Name: ");
            String name = sc.nextLine();

            // Number of subjects
            System.out.print("Enter Number of Subjects: ");
            int subjects = sc.nextInt();

            int total = 0;
            int highest = Integer.MIN_VALUE;
            int lowest = Integer.MAX_VALUE;

            // Loop for marks input
            for (int i = 1; i <= subjects; i++) {

                int mark;

                // Input validation
                do {
                    System.out.print("Enter marks for Subject " + i + " (0-100): ");
                    mark = sc.nextInt();

                    if (mark < 0 || mark > 100) {
                        System.out.println("Invalid marks! Enter between 0 and 100.");
                    }

                } while (mark < 0 || mark > 100);

                total += mark;

                // Highest mark
                if (mark > highest) {
                    highest = mark;
                }

                // Lowest mark
                if (mark < lowest) {
                    lowest = mark;
                }
            }

            // Calculate average
            double average = (double) total / subjects;

            // Grade calculation
            String grade;

            if (average >= 90) {
                grade = "A+";
            } else if (average >= 80) {
                grade = "A";
            } else if (average >= 70) {
                grade = "B";
            } else if (average >= 60) {
                grade = "C";
            } else if (average >= 50) {
                grade = "D";
            } else {
                grade = "F";
            }

            // Pass/Fail status
            String status = (average >= 50) ? "PASS" : "FAIL";

            // Remarks
            String remarks;

            if (average >= 90) {
                remarks = "Excellent Performance!";
            } else if (average >= 75) {
                remarks = "Very Good!";
            } else if (average >= 60) {
                remarks = "Good Job!";
            } else if (average >= 50) {
                remarks = "Needs Improvement.";
            } else {
                remarks = "Poor Performance.";
            }

            // Display result
            System.out.println("\n========================================");
            System.out.println("           RESULT SUMMARY");
            System.out.println("========================================");

            System.out.println("Student Name : " + name);
            System.out.println("Total Marks  : " + total);
            System.out.println("Average (%)  : " + average);
            System.out.println("Grade        : " + grade);
            System.out.println("Status       : " + status);
            System.out.println("Highest Mark : " + highest);
            System.out.println("Lowest Mark  : " + lowest);
            System.out.println("Remarks      : " + remarks);

            // Continue option
            sc.nextLine();

            System.out.print("\nDo you want to calculate another student result? (Y/N): ");
            continueProgram = sc.nextLine().charAt(0);

        } while (continueProgram == 'Y' || continueProgram == 'y');

        System.out.println("\nThank you for using Student Grade Calculator!");

        sc.close();
    }
}