public class Arrays {
    public static void main(String[] args) {
        // Declaration + allocation (all elements default to 0)
        int[] caScores = new int[4];
        caScores[0] = 18;
        caScores[1] = 15;

        // Or direct initializer
        int[] marks = {18, 15, 20, 14};

        // Classic loop vs Enhanced for-each loop
        for (int i = 0; i < marks.length; i++) {
            System.out.println("Quiz " + (i + 1) + ": " + marks[i]);
        }

        for (int m : marks) {
            System.out.println("Score: " + m);
        }

        int[][] grid = {
            {80, 90},
            {75, 85},
            {92, 88}
        };
    }
}
