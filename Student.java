
public class Student {

    int id;
    String firstName;
    String lastName;
    String email;
    String batch;
    boolean active;

    public Student(int id, String firstName, String lastName,
            String email, String batch) {

        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.batch = batch;
        this.active = true;
    }
}
