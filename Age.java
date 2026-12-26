/**
 * Check your age and welcomes the user
 * 
 * @author lipemlidjobjr
 * @date 2026-12-26
 */
import java.util.Scanner;

public class Age {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("How old are you? ");
        int age = sc.nextInt();

        if (age >= 18) {
            System.out.println("Welcome to Year 2!");
        } else {
            System.out.println("Wait a little bit!");
        }

        sc.close();
    }
}