/**
 * Converts letter grades to grade points on a 4.0 scale.
 *
 * @author Ahmed Chandio
 */
public final class GradePoints {

    private GradePoints() {
    }

    public static double fromLetter(String grade) {
        if (grade == null) {
            throw new IllegalArgumentException("Grade cannot be null");
        }
        switch (grade.trim().toUpperCase()) {
            case "A":
                return 4.0;
            case "A-":
                return 3.7;
            case "B+":
                return 3.3;
            case "B":
                return 3.0;
            case "B-":
                return 2.7;
            case "C+":
                return 2.3;
            case "C":
                return 2.0;
            case "C-":
                return 1.7;
            case "D+":
                return 1.3;
            case "D":
                return 1.0;
            case "F":
                return 0.0;
            default:
                throw new IllegalArgumentException("Unknown grade: " + grade);
        }
    }
}
