/**
 * Use primitives, variables and operators correctly
 * 
 * @author lipemlidjobjr
 * @date 2026-11-30
 */
public class HelloICT {
    public static void main(String[] args) {
        System.out.println("Java Programming I, let's go!");

        int age = 20;
        double gpa = 3.7;
        float rate = 2.5f;
        char grade = 'A';
        boolean passed = true;
        String name = "Karell";

        System.out.println(7 / 2);
        System.out.println(7.0 / 2);
        System.out.println((int) 9.99);
        System.out.println(17 % 5);
        int total = 7;
        System.out.println((double) total / 2);

        int score = 85;
        final int MAX_SCORE = 100;
        final double PI = 3.14159;
        // MAX_SCORE = 120;     // compile error: can't assign to final
    }
}