// File 2: Main.java
public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Junior", 3.4);
        Student s2 = new Student("Amina", 3.9);

        s1.introduce(); // Prints: Hi, I'm Junior and my GPA is 3.4
        s2.introduce(); // Prints: Hi, I'm Amina and my GPA is 3.9
    }
}