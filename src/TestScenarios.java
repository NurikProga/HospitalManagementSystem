public class TestScenarios {
    private static void check(boolean ok, String label) {
        if (!ok) throw new AssertionError(label);
        System.out.println("PASS: " + label);
    }

    public static void main(String[] args) {
        Patient p = new Patient("Amina", 29, "Asthma", 5000);
        Doctor d = new Doctor("Arzuhan", 45, "General medicine", 7000);
        check(p.getId() != d.getId(), "Unique IDs across subclasses");
        Patient bad = new Patient("", -1, "", -100);
        Doctor badDoctor = new Doctor(null, 121, "", Double.NaN);
        check(bad.getName().equals("Unknown") && bad.getAge() == 0 && bad.getOutstandingBalance() == 0, "Invalid patient constructor defaults");
        check(badDoctor.getName().equals("Unknown") && badDoctor.getAge() == 0 && badDoctor.getSalary() == 0, "Invalid doctor constructor defaults");
        check(!p.setName(" ") && !p.setAge(-1) && !d.setSalary(-1) && p.getName().equals("Amina") && p.getAge() == 29 && d.getSalary() == 7000, "Invalid setters leave values unchanged");
        check(p.addCharge(2000) && p.getOutstandingBalance() == 7000, "Charge 2000: balance 7000");
        check(p.payBill(3000) && p.getOutstandingBalance() == 4000, "Pay 3000: balance 4000");
        check(!p.payBill(5000) && p.getOutstandingBalance() == 4000, "Overpayment rejected");
        check(!p.addCharge(0) && !p.addCharge(-1) && !p.addCharge(Double.NaN) && !p.payBill(Double.POSITIVE_INFINITY) && p.getOutstandingBalance() == 4000, "Invalid amounts rejected");
        Department department = new Department("General", new Doctor[]{d});
        Appointment appointment = new Appointment(p, d, "2026-12-30", "09:00", "101");
        check(department.getDoctors()[0] == d && appointment.getPatient() == p && appointment.getDoctor() == d && appointment.getRoom().equals("101"), "Linked objects and owned details");
        check(d.setSpecialization("Family medicine") && appointment.toString().contains("Family medicine"), "Shared doctor update");
        department.displayInfo();
        appointment.displayInfo();
    }
}