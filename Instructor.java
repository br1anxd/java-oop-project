public class Instructor extends Person {
    private String office;

    public Instructor(String id, String name, String office) {
        super(id, name);
        this.office = office;
    }

    @Override
    public String getContactInfo() {
        return "Office: " + office;
    }
}
