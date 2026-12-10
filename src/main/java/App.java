
import java.util.ArrayList;
import java.util.List;

public class App {
	public static void main(String[] args) {

        List<Student> students = new ArrayList<>();

        students.add(new Student(101, "Rahul", "Java"));
        students.add(new Student(102, "Priya", "Python"));
        students.add(new Student(103, "Amit", "DevOps"));

        System.out.println("STUDENT MANAGEMENT SYSTEM");

        for (Student student : students) {
            student.displayDetails();
            System.out.println("-------------------");
        }
    }
}
