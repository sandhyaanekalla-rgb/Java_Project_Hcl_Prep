
import java.util.ArrayList;

public class StudentManager {

    ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student s) {

        students.add(s);
        College.totalStudents++;

        System.out.println("Student added successfully");
    }

    public void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No student found from main branch");
        }
        else {
            for (Student s : students) {
                s.displayDetails();
            }
        }
    }

    public void searchStudent(int id) {

        for (Student s : students) {

            if (s.getStu_id() == id) {

                System.out.println("Student found");
                s.displayDetails();
                return;
            }
        }

        System.out.println("Student not found");
    }

    public void deleteStudent(int id) {

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).getStu_id() == id) {

                students.remove(i);
                College.totalStudents--;

                System.out.println("Student deleted successfully");
                return;
            }
        }

        System.out.println("Student not found");
    }
}
