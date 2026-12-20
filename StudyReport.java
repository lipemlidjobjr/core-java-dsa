/**
 * Asks for a student's name, study minutes, and completed exercises, then prints a report.
 * 
 * @author lipemlidjobjr
 * @date 2026-12-20
 */
import java.util.Scanner;

public class StudyReport {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("What's your name: ");
        String studentName = input.nextLine();

        System.out.print("In how many minutes did you study? ");
        int studyMinutes = input.nextInt();

        System.out.print("How many exercises did you complete? ");
        int completedExercises = input.nextInt();

        final int TARGET_MINUTES = 120;

        int hours = studyMinutes / 60;
        double decimalHours = studyMinutes / 60.0;
        int remainingMinutes = studyMinutes % 60;
        boolean metTarget = studyMinutes >= TARGET_MINUTES;

        System.out.println("\n--- SWE Student Report ---");
        System.out.println("Name: " + studentName);
        System.out.println("Study time: " + hours + "h " + remainingMinutes + "m");
        System.out.printf("Hours in decimal: %.2f%n", decimalHours);
        System.out.println("Exercises: " + completedExercises);
        System.out.println("Target Met: " + metTarget);
        input.close();
    }
}