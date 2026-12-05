import java.util.ArrayList;

public class StudentService {

    private ArrayList<Student> students = new ArrayList<>();

    public Student addStudent(String firstName, String lastName,
                              String email, String batch) {

        int studentId = IdGenerator.getNextStudentId();

        Student student = new Student(
            studentId,
            firstName,
            lastName,
            email,
            batch
        );

        students.add(student);

        return student;
    }

    public ArrayList<Student> listStudents() {
        return new ArrayList<>(students);
    }

    public int getStudentCount() {
        return students.size();
    }
}