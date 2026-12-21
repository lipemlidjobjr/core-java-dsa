/**
 * Reads study minutes, completed exercises, and whether the session was saved
 * 
 * @author lipemlidjobjr
 * @date 2026-12-21
 */
import java.util.Scanner;

public class StudySessionCheck {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        final int TARGET_MINUTES = 120;
        final int REQUIRED_EXERCISES = 2;

        System.out.print("Study minutes: ");
        int studyMinutes = input.nextInt();

        System.out.print("Completed exercises: ");
        int completedExercises = input.nextInt();

        System.out.print("Session saved (true/false): ");
        boolean sessionSaved = input.nextBoolean();

        if (studyMinutes < 0 || completedExercises < 0) {
            System.out.println("Error: Minutes and exercises cannot be negative.");
        } else if (!sessionSaved) {
            System.out.println("Session not saved. No progress status assigned.");
        } else {
            boolean timeTargetMet = studyMinutes >= TARGET_MINUTES;
            boolean practiceTargetMet = completedExercises >= REQUIRED_EXERCISES;

            if (timeTargetMet && practiceTargetMet) {
                System.out.println("Time and practice targets met");
            } else if (timeTargetMet) {
                System.out.println("Time target met; practice target not met.");
            } else if (practiceTargetMet) {
                int minutesRemaining = TARGET_MINUTES - studyMinutes;

                System.out.println("Practice target met; time target not met.");
                System.out.println("Minutes remaining: " + minutesRemaining);
            } else {
                int minutesRemaining = TARGET_MINUTES - studyMinutes;
                int exercisesRemaining = REQUIRED_EXERCISES - completedExercises;
                
                System.out.println("Time and practice targets not met");
                System.out.println("Minutes remaining: " + minutesRemaining);
                System.out.println("Exercises remaining: " + exercisesRemaining);
            }
        }
        System.out.println("Review complete.");
        input.close();
    }
}
