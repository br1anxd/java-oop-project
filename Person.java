public abstract class Person {
    private String id;
    private String name;

    protected Person(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public final String getId() {
        return id;
    }

    public final String getName() {
        return name;
    }

    // Polymorphic method
    public abstract String getContactInfo();

    @Override
    public String toString() {
        return id + " - " + name;
    }
}
