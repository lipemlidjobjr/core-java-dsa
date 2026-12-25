import java.util.Scanner;

public class CampusCheckIn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your moto fare (FCFA): ");
        int fare = sc.nextInt();

        System.out.print("Enter your full name");
        String name = sc.nextLine();

        System.out.println("Student: " + name + " | Paid: " + fare + "FCFA");
        sc.close();
    }
}