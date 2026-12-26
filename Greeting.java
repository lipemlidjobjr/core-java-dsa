import java.util.Scanner;

public class Greeting {
    public static void main(String[] args) {
        Scanner mic = new Scanner(System.in);

        System.out.print("What is your name? ");
        String name = mic.nextLine();

        System.out.print("How old are you? ");
        int age = mic.nextInt();

        System.out.println("Yo " + name + ", you are " + age + " years old!");
        mic.close();

        int money = 200;

        if (money >= 300) {
            System.out.println("Take a taxi.");
        } else if (money >= 150) {
            System.out.println("Take a moto.");
        } else {
            System.out.println("Bestie, start trekking...");
        }

        for (int i = 1; i <= 5; i++) {
            System.out.println("Round " + i + ": I will pass Java");
        }

        int[] scores = {14, 18, 11};
        System.out.println(scores[0]);
        System.out.println(scores[1]);
        System.out.println(scores[2]);
    }
}