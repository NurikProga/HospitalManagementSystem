public class Doctor extends Person {
    private String specialization;
    private double salary;

    public Doctor() {
        super();
        specialization = "Unknown";
        salary = 0;
    }

    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age);
        this.specialization = "Unknown";
        this.salary = 0;
        setSpecialization(specialization);
        setSalary(salary);
    }

    private static boolean validSpecialization(String value) {
        return value != null && !value.isBlank();
    }

    private static boolean validSalary(double value) {
        return Double.isFinite(value) && value >= 0;
    }

    public String getSpecialization() {
        return specialization;
    }

    public double getSalary() {
        return salary;
    }

    public boolean setSpecialization(String value) {
        if (!validSpecialization(value)) return false;
        specialization = value.trim();
        return true;
    }

    public boolean setSalary(double value) {
        if (!validSalary(value)) return false;
        salary = value;
        return true;
    }

    @Override
    public void displayInfo() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Doctor{id=" + getId() + ", name=" + getName() + ", age=" + getAge() + ", specialization=" + specialization + ", salary=" + salary + "}";
    }
}