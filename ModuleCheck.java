/**
 * Accepts exactly JAVA or PYTHON, with case-sensitive matching
 * 
 * @author lipemlidjobjr
 * @date 2026-12-21
 */
import java.util.Scanner;

public class ModuleCheck {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Module code: ");
        String moduleCode = input.nextLine();

        if (moduleCode.equals("JAVA")) {
            System.out.println("Java revision selected.");
        } else if (moduleCode.equals("PYTHON")) {
            System.out.println("Python revision selected.");
        } else {
            System.out.println("Invalid module code.");
        }
        input.close();
    }
}
