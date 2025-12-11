import java.io.IOException;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // Polymorphic objects
        Person s1 = new Student("S001", "Arbana Berisha", "arbana@umt.com");
        Person s2 = new Student("S002", "Brian Doci", "brian@umt.com");

        Course c1 = new Course("CS101", "Introduction to Programming");
        Course c2 = new Course("OOP101", "Object Oriented Programming");

        EnrollmentManager mgr = new EnrollmentManager();

        mgr.addStudent((Student) s1);
        mgr.addStudent((Student) s2);
        mgr.addCourse(c1);
        mgr.addCourse(c2);

        // Exception handling example #1 (safe enrollment)
        try {
            mgr.enroll("S001", "CS101");
            mgr.enroll("S002", "CS101");

            // This course doesn't exist → error expected
            mgr.enroll("S002", "MA101");
        } catch (EnrollmentException e) {
            System.out.println("Enrollment Error: " + e.getMessage());
        }

        System.out.println("\nEnrollments for CS101:");
        List<Student> enrolled = mgr.listEnrollments("CS101");
        for (Student s : enrolled) {
            System.out.println(s);
        }

        // File I/O example: write + read
        try {
            mgr.saveEnrollmentsToFile("enrollments.txt");
            System.out.println("\nSaved enrollments to enrollments.txt");

            System.out.println("\nReading file content:");
            mgr.readEnrollmentFile("enrollments.txt");
        } catch (IOException e) {
            System.out.println("File I/O Error: " + e.getMessage());
        }
    }
}
