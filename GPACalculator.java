import java.util.Scanner;

/**
 * GPA and CGPA calculator for university students.
 *
 * Enter each course's credit hours and grade points (4.0 scale).
 * Semester GPA = sum(creditHours * gradePoints) / sum(creditHours).
 * CGPA combines previous semesters with the current one.
 *
 * @author Ahmed Chandio
 */
public class GPACalculator {

    public static double semesterGpa(double[] creditHours, double[] gradePoints) {
        double weightedSum = 0;
        double totalCredits = 0;
        for (int i = 0; i < creditHours.length; i++) {
            weightedSum += creditHours[i] * gradePoints[i];
            totalCredits += creditHours[i];
        }
        return totalCredits == 0 ? 0 : weightedSum / totalCredits;
    }

    public static double cgpa(double previousCgpa, double previousCredits,
                              double semesterGpa, double semesterCredits) {
        double totalCredits = previousCredits + semesterCredits;
        if (totalCredits == 0) {
            return 0;
        }
        return (previousCgpa * previousCredits + semesterGpa * semesterCredits) / totalCredits;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("How many courses this semester? ");
        int courses = scanner.nextInt();
        double[] credits = new double[courses];
        double[] points = new double[courses];
        for (int i = 0; i < courses; i++) {
            System.out.print("Course " + (i + 1) + " credit hours: ");
            credits[i] = scanner.nextDouble();
            System.out.print("Course " + (i + 1) + " grade points (0.0 - 4.0): ");
            points[i] = scanner.nextDouble();
        }
        double gpa = semesterGpa(credits, points);
        double semesterCredits = 0;
        for (double credit : credits) {
            semesterCredits += credit;
        }
        System.out.printf("Semester GPA: %.2f%n", gpa);

        System.out.print("Previous CGPA (0 if first semester): ");
        double previousCgpa = scanner.nextDouble();
        System.out.print("Previous total credit hours: ");
        double previousCredits = scanner.nextDouble();
        System.out.printf("New CGPA: %.2f%n",
                cgpa(previousCgpa, previousCredits, gpa, semesterCredits));
        scanner.close();
    }
}
