public class Person {

    // Static counter shared by Person and every subclass, so IDs are unique across all people
    private static int nextId = 1;

    // Protected: subclasses can read it directly. There is no setter, so it cannot change.
    protected final int id;

    // Private: only Person's own code can touch these fields
    private String name;
    private int age;

    // Package-private (no modifier): visible to classes in the same package (see Step 13)
    String campus = "Astana IT University";

    public Person() {
        this("Unknown", 18);   // reuses the parameterized constructor, so the ID is generated once
    }

    public Person(String name, int age) {
        this.id = nextId++;
        this.name = "Unknown"; // valid defaults first, then validated setters
        this.age = 18;
        setName(name);
        setAge(age);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setName(String name) {
        if (isValidName(name)) {
            this.name = name.trim();
        } else {
            System.out.println("Invalid name. Previous name kept: " + this.name);
        }
    }

    public void setAge(int age) {
        if (isValidAge(age)) {
            this.age = age;
        } else {
            System.out.println("Invalid age: " + age + ". Previous age kept: " + this.age);
        }
    }

    // Private helpers hide the validation rules from subclasses
    private boolean isValidName(String name) {
        return name != null && !name.trim().isEmpty();
    }

    private boolean isValidAge(int age) {
        return age >= 0 && age <= 120;
    }

    public void displayInfo() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    @Override
    public String toString() {
        return "ID=" + id + ", name=" + name + ", age=" + age;
    }
}
