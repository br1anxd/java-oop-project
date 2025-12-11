import java.io.*;
import java.util.*;

public class EnrollmentManager {
    private final Map<String, Student> students = new HashMap<>();
    private final Map<String, Course> courses = new HashMap<>();
    private final Map<String, List<Student>> enrollments = new HashMap<>();

    public void addStudent(Student s) {
        students.put(s.getId(), s);
    }

    public void addCourse(Course c) {
        courses.put(c.getCode(), c);
    }

    public void enroll(String studentId, String courseCode) throws EnrollmentException {
        if (!students.containsKey(studentId)) {
            throw new EnrollmentException("Student not found: " + studentId);
        }

        if (!courses.containsKey(courseCode)) {
            throw new EnrollmentException("Course not found: " + courseCode);
        }

        enrollments.putIfAbsent(courseCode, new ArrayList<>());
        enrollments.get(courseCode).add(students.get(studentId));
    }

    public List<Student> listEnrollments(String courseCode) {
        return enrollments.getOrDefault(courseCode, new ArrayList<>());
    }

    // File I/O — save enrollments
    public void saveEnrollmentsToFile(String filename) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (String course : enrollments.keySet()) {
                writer.write("Course: " + course + "\n");
                for (Student s : enrollments.get(course)) {
                    writer.write("  - " + s.toString() + "\n");
                }
            }
        }
    }

    // File I/O — read and print
    public void readEnrollmentFile(String filename) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }
    }
}
