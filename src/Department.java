public class Department {
    private String name;
    private Doctor[] doctors;

    public Department(String name, Doctor[] doctors) {
        this.name = name == null || name.isBlank() ? "Unknown" : name.trim();
        this.doctors = doctors == null ? new Doctor[0] : doctors.clone();
    }

    public String getName() {
        return name;
    }

    public Doctor[] getDoctors() {
        return doctors.clone();
    }

    public void displayInfo() {
        System.out.println("Department: " + name);
        for (Doctor doctor : doctors) {
            if (doctor != null) System.out.println("  " + doctor.identityLabel() + " - " + doctor.getSpecialization());
        }
    }

    @Override
    public String toString() {
        return "Department{name=" + name + ", doctors=" + doctors.length + "}";
    }
}