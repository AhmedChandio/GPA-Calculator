/** Simple checks for GPACalculator, run with: java GPACalculatorTest */
public class GPACalculatorTest {
    public static void main(String[] args) {
        double gpa = GPACalculator.semesterGpa(
                new double[] {3, 3, 2}, new double[] {4.0, 3.7, 3.3});
        check(Math.abs(gpa - 3.7125) < 0.0001, "semester GPA");

        double cgpa = GPACalculator.cgpa(3.5, 30, 3.71, 8);
        check(Math.abs(cgpa - 3.5442) < 0.001, "CGPA");

        check(GPACalculator.semesterGpa(new double[] {}, new double[] {}) == 0,
                "empty semester");
        System.out.println("All GPA calculator tests passed.");
    }

    private static void check(boolean condition, String name) {
        if (!condition) {
            throw new AssertionError("Failed: " + name);
        }
    }
}
