/**
 * Control Flow 
 * 
 * @author lipemlidjobjr
 * @date 2026-12-01
 */
public class Grades {
    public static void main(String[] args) {
        int marks = 72;
        if (marks >= 80) {
            System.out.println("Grade A");
        } else if (marks >= 70) {
            System.out.println("Grade B");
        } else if (marks >= 60) {
            System.out.println("Grade C");
        } else {
            System.out.println("Retake, soldier");
        }


        int day = 6;
        switch(day) {
            case 6:
            case 7:
                System.out.println("Weekend");
                break;
            default:
                System.out.println("Weekday");
        }

        for (int i = 1; i <= 3; i++) {
            System.out.println(i + " ");
        }
        System.out.println();

        int n = 5;
        while (n > 0) {
            System.out.println(n + " ");
            n--;
        }

        int x;
        do {
            x = 10;
        } while (x < 0);

        for (int i = 1; i <= 5; i++) {
            if (i == 3) continue;
            if (i == 5) break;
            System.out.println(i + " ");
        }

        int notes = 64;
        String status = (marks >= 50) ? "PASS" : "FAIL";
        System.out.println(marks > 60 ? "Good" : "Try again");
    }
}