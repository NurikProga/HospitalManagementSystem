public class Person {
    protected int id;
    private String name;
    private int age;
    private static int idGenerator = 1;

    public Person() {
        id = idGenerator++;
        name = "Unknown";
        age = 0;
    }

    public Person(String name, int age) {
        this();
        setName(name);
        setAge(age);
    }

    private static boolean validName(String value) {
        return value != null && !value.isBlank();
    }

    private static boolean validAge(int value) {
        return value >= 0 && value <= 120;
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

    public boolean setName(String value) {
        if (!validName(value)) return false;
        name = value.trim();
        return true;
    }

    public boolean setAge(int value) {
        if (!validAge(value)) return false;
        age = value;
        return true;
    }

    String identityLabel() {
        return getName() + " (#" + getId() + ")";
    }

    public void displayInfo() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Person{id=" + id + ", name=" + name + ", age=" + age + "}";
    }
}