import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Student grade calculator: enter marks for several subjects and get the percentage,
 * letter grade, grade point and overall GPA on a 5.0 scale (Bangladesh-style).
 *
 * Compile and run:   javac GradeCalculator.java && java GradeCalculator
 * Run the built-in tests:   java GradeCalculator --test
 */
public class GradeCalculator {

    /** Letter grade for a percentage. */
    static String letter(double percent) {
        if (percent >= 80) return "A+";
        if (percent >= 70) return "A";
        if (percent >= 60) return "A-";
        if (percent >= 50) return "B";
        if (percent >= 40) return "C";
        if (percent >= 33) return "D";
        return "F";
    }

    /** Grade point on a 5.0 scale (80+ = 5.0, 70-79 = 4.0, 60-69 = 3.5, 50-59 = 3.0, 40-49 = 2.0, 33-39 = 1.0). */
    static double gradePoint(double percent) {
        if (percent >= 80) return 5.0;
        if (percent >= 70) return 4.0;
        if (percent >= 60) return 3.5;
        if (percent >= 50) return 3.0;
        if (percent >= 40) return 2.0;
        if (percent >= 33) return 1.0;
        return 0.0;
    }

    /** Average grade point; a failing subject (0.0) makes the overall GPA 0.0. */
    static double gpa(List<Double> percents) {
        if (percents.isEmpty()) throw new IllegalArgumentException("No subjects entered");
        double total = 0;
        for (double p : percents) {
            double point = gradePoint(p);
            if (point == 0.0) return 0.0;
            total += point;
        }
        return total / percents.size();
    }

    static double percentage(double obtained, double full) {
        if (full <= 0) throw new IllegalArgumentException("Full marks must be positive");
        if (obtained < 0 || obtained > full) throw new IllegalArgumentException("Marks must be between 0 and " + full);
        return obtained / full * 100.0;
    }

    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    static void runTests() {
        check(letter(85).equals("A+") && letter(33).equals("D") && letter(32.9).equals("F"), "letters");
        check(gradePoint(79.9) == 4.0 && gradePoint(80) == 5.0, "grade points");
        check(Math.abs(gpa(List.of(90.0, 70.0)) - 4.5) < 1e-9, "gpa average");
        check(gpa(List.of(90.0, 20.0)) == 0.0, "fail rule");
        check(Math.abs(percentage(45, 60) - 75.0) < 1e-9, "percentage");
        try {
            percentage(101, 100);
            check(false, "should reject marks above full marks");
        } catch (IllegalArgumentException expected) {
            // ok
        }
        System.out.println("All grade calculator tests passed.");
    }

    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("--test")) {
            runTests();
            return;
        }
        Scanner in = new Scanner(System.in);
        System.out.print("Number of subjects: ");
        int count = Integer.parseInt(in.nextLine().trim());
        List<Double> percents = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            try {
                System.out.print("Subject " + i + " marks obtained: ");
                double obtained = Double.parseDouble(in.nextLine().trim());
                System.out.print("Subject " + i + " full marks: ");
                double full = Double.parseDouble(in.nextLine().trim());
                double p = percentage(obtained, full);
                percents.add(p);
                System.out.printf("  %.1f%%  grade %s  point %.1f%n", p, letter(p), gradePoint(p));
            } catch (IllegalArgumentException e) {
                System.out.println("  Invalid input (" + e.getMessage() + "), please enter this subject again.");
                i--;
            }
        }
        double sum = 0;
        for (double p : percents) sum += p;
        System.out.printf("%nAverage: %.1f%%  Overall GPA (5.0 scale): %.2f%n", sum / percents.size(), gpa(percents));
    }
}
