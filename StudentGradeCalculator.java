import java.util.Scanner;

/**
 * CodSoft Java Development Internship — Task 2: Student Grade Calculator.
 * Accepts marks out of 100, then displays total, average and grade.
 */
public class StudentGradeCalculator {

    private static String calculateGrade(double average) {
        // Grade bands are sample bands; adjust if your institution specifies others.
        if (average >= 90) {
            return "A+";
        } else if (average >= 80) {
            return "A";
        } else if (average >= 70) {
            return "B";
        } else if (average >= 60) {
            return "C";
        } else if (average >= 50) {
            return "D";
        } else if (average >= 40) {
            return "E";
        }
        return "F";
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("======================================");
        System.out.println("       STUDENT GRADE CALCULATOR");
        System.out.println("======================================");

        int subjectCount;
        while (true) {
            System.out.print("Enter the number of subjects: ");
            if (scanner.hasNextInt()) {
                subjectCount = scanner.nextInt();
                if (subjectCount > 0) {
                    break;
                }
            } else {
                scanner.next();
            }
            System.out.println("Please enter a positive whole number.");
        }

        double totalMarks = 0;

        for (int i = 1; i <= subjectCount; i++) {
            double mark;
            while (true) {
                System.out.print("Enter marks for subject " + i + " (0–100): ");
                if (scanner.hasNextDouble()) {
                    mark = scanner.nextDouble();
                    if (mark >= 0 && mark <= 100) {
                        break;
                    }
                } else {
                    scanner.next();
                }
                System.out.println("Invalid marks. Enter a value from 0 to 100.");
            }
            totalMarks += mark;
        }

        double average = totalMarks / subjectCount;
        String grade = calculateGrade(average);

        System.out.println("\n============= RESULT =============");
        System.out.println("Number of subjects : " + subjectCount);
        System.out.printf("Total marks        : %.2f / %.2f%n",
                totalMarks, subjectCount * 100.0);
        System.out.printf("Average percentage : %.2f%%%n", average);
        System.out.println("Grade              : " + grade);
        System.out.println("==================================");

        scanner.close();
    }
}
