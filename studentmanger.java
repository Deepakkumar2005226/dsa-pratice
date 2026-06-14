import java.util.ArrayList;

public class StudentManager {

    ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student Added Successfully!");
    }

    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No Students Found.");
            return;
        }

        System.out.println("\nStudent List:");
        for (Student s : students) {
            System.out.println("ID: " + s.id +
                               ", Name: " + s.name +
                               ", Age: " + s.age);
        }
    }
}
