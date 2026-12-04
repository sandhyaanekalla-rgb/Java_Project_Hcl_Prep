
public class Student extends Person {

    int stu_id;
    String dept;
    double marks;

    Student(int id, String name, int age, String d, double m) {

        super(age, name);

        stu_id = id;
        dept = d;
        marks = m;
    }

    public int getStu_id() {
        return stu_id;
    }

    @Override
    public void displayDetails() {

        System.out.println("Student Details");
        System.out.println("-----------------");

        getter();

        System.out.println("Student ID: " + stu_id);
        System.out.println("Department: " + dept);
        System.out.println("Marks: " + marks);

        calGrade();
    }

    public void calGrade() {

        if (marks >= 90)
            System.out.println("Grade A");
        else if (marks >= 80)
            System.out.println("Grade B");
        else if (marks >= 60)
            System.out.println("Grade C");
        else
            System.out.println("Fail");
    }
}
