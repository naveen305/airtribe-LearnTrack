public class Student {

    private int id;
    private String firstName;
    private String lastName;
    private String email;
    private String batch;
    private boolean active;

    // Parameterized constructor
    public Student(int id, String firstName, String lastName,
                   String email, String batch) {

        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.batch = batch;
        this.active = true;
    }

    // Overloaded constructor
    public Student(int id, String firstName,
                   String lastName, String batch) {

        this(id, firstName, lastName, "", batch);
    }

    // Getters

    public int getId() {
        return this.id;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public String getEmail() {
        return this.email;
    }

    public String getBatch() {
        return this.batch;
    }

    public boolean isActive() {
        return this.active;
    }

    // Setters

    public void setId(int id) {
        this.id = id;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}