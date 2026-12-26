// File 1: Student.java
public class Student {
    String name;
    double gpa;

    // A Constructor: how you fill out a brand new card!
    public Student(String n, double g) {
        name = n;
        gpa = g;
    }

    // Something a Student can DO:
    public void introduce() {
        System.out.println("Hi, I'm " + name + " and my GPA is " + gpa);
    }
}