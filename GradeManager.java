import java.util.ArrayList;

public class GradeManager {

    private ArrayList<StudentGrade> students;

    public GradeManager() {
        students = new ArrayList<>();
    }

    public void addStudent(StudentGrade student) {
        students.add(student);
        System.out.println("Student marks added successfully!");
    }

    public ArrayList<StudentGrade> getAllStudents() {
        return students;
    }

    public int getStudentCount() {
        return students.size();
    }
}