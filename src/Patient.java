public class Patient extends Person implements Billable {
    private String diagnosis;
    private double outstandingBalance;

    public Patient() {
        super();
        diagnosis = "Unknown";
        outstandingBalance = 0;
    }

    public Patient(String name, int age, String diagnosis, double balance) {
        super(name, age);
        this.diagnosis = "Unknown";
        this.outstandingBalance = 0;
        setDiagnosis(diagnosis);
        if (validNonNegative(balance)) this.outstandingBalance = balance;
    }

    private static boolean validDiagnosis(String value) {
        return value != null && !value.isBlank();
    }

    private static boolean validNonNegative(double value) {
        return Double.isFinite(value) && value >= 0;
    }

    private static boolean validPositive(double value) {
        return Double.isFinite(value) && value > 0;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    public boolean setDiagnosis(String value) {
        if (!validDiagnosis(value)) return false;
        diagnosis = value.trim();
        return true;
    }

    @Override
    public boolean addCharge(double amount) {
        if (!validPositive(amount) || !Double.isFinite(outstandingBalance + amount)) return false;
        outstandingBalance += amount;
        return true;
    }

    @Override
    public boolean payBill(double amount) {
        if (!validPositive(amount) || amount > outstandingBalance) return false;
        outstandingBalance -= amount;
        return true;
    }

    public String idSummary() {
        return "Protected ID: " + id + ", getter ID: " + getId();
    }

    @Override
    public void displayInfo() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Patient{id=" + getId() + ", name=" + getName() + ", age=" + getAge() + ", diagnosis=" + diagnosis + ", balance=" + outstandingBalance + "}";
    }
}