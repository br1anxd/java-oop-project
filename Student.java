public class Student extends Person {
    private String email;

    public Student(String id, String name, String email) {
        super(id, name);
        this.email = email;
    }

    @Override
    public String getContactInfo() {
        return "Email: " + email;
    }

    @Override
    public String toString() {
        return super.toString() + " (" + email + ")";
    }
}
