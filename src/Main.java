import java.util.Scanner;

public class Main {
    private static Person findPerson(Person[] people, int id) {
        for (Person p : people) if (p.getId() == id) return p;
        return null;
    }

    private static Patient findPatient(Patient[] patients, int id) {
        for (Patient p : patients) if (p.getId() == id) return p;
        return null;
    }

    private static Doctor findDoctor(Doctor[] doctors, int id) {
        for (Doctor d : doctors) if (d.getId() == id) return d;
        return null;
    }

    private static int readId(Scanner in) {
        System.out.print("ID: ");
        if (!in.hasNextInt()) {
            if (in.hasNextLine()) in.nextLine();
            return -1;
        }
        int id = in.nextInt();
        in.nextLine();
        return id;
    }

    private static double readAmount(Scanner in) {
        System.out.print("Amount: ");
        if (!in.hasNextDouble()) {
            if (in.hasNextLine()) in.nextLine();
            return Double.NaN;
        }
        double value = in.nextDouble();
        in.nextLine();
        return value;
    }

    public static void main(String[] args) {
        Patient p1 = new Patient();
        p1.setName("Amina");
        p1.setAge(29);
        p1.setDiagnosis("Asthma");
        p1.addCharge(5000);
        Patient[] patients = {p1, new Patient("Daniyar", 42, "Fracture", 1200), new Patient("Mira", 35, "Migraine", 0)};
        Doctor d1 = new Doctor();
        d1.setName("Aruzhan");
        d1.setAge(40);
        d1.setSpecialization("General medicine");
        d1.setSalary(6000);
        Doctor[] doctors = {d1, new Doctor("Timur", 48, "Cardiology", 8000), new Doctor("Dana", 37, "Neurology", 7500)};
        Department[] departments = {new Department("Medicine", new Doctor[]{doctors[0], doctors[1]}), new Department("Neurology", new Doctor[]{doctors[2]})};
        Appointment[] appointments = {new Appointment(patients[0], doctors[0], "2026-12-30", "09:00", "101"), new Appointment(patients[1], doctors[1], "2026-12-30", "10:00", "102"), new Appointment(patients[2], doctors[2], "2026-12-31", "11:00", "103")};
        Person[] people = {patients[0], patients[1], patients[2], doctors[0], doctors[1], doctors[2]};
        System.out.println("Polymorphic display:");
        for (Person person : people) person.displayInfo();
        System.out.println("Shared doctor before update:");
        appointments[0].displayInfo();
        doctors[0].setSpecialization("Family medicine");
        System.out.println("Shared doctor after update:");
        appointments[0].displayInfo();
        Scanner in = new Scanner(System.in);
        while (true) {
            System.out.println("\n1 Patients | 2 Doctors | 3 Departments | 4 Appointments | 5 Find person | 6 Add charge | 7 Pay bill | 8 Update specialization | 0 Exit");
            System.out.print("Choice: ");
            if (!in.hasNextInt()) {
                if (!in.hasNextLine()) break;
                in.nextLine();
                System.out.println("Invalid choice.");
                continue;
            }
            int choice = in.nextInt();
            in.nextLine();
            if (choice == 0) {
                System.out.println("Goodbye.");
                break;
            }
            switch (choice) {
                case 1:
                    for (Patient p : patients) p.displayInfo();
                    break;
                case 2:
                    for (Doctor d : doctors) d.displayInfo();
                    break;
                case 3:
                    for (Department d : departments) d.displayInfo();
                    break;
                case 4:
                    for (Appointment a : appointments) a.displayInfo();
                    break;
                case 5:
                    Person person = findPerson(people, readId(in));
                    if (person == null) System.out.println("Person not found or invalid ID.");
                    else person.displayInfo();
                    break;
                case 6:
                case 7:
                    Patient patient = findPatient(patients, readId(in));
                    if (patient == null) {
                        System.out.println("Patient not found or invalid ID.");
                        break;
                    }
                    double amount = readAmount(in);
                    boolean ok = choice == 6 ? patient.addCharge(amount) : patient.payBill(amount);
                    System.out.println(ok ? "Operation successful. Balance: " + patient.getOutstandingBalance() : "Operation rejected; balance unchanged.");
                    break;
                case 8:
                    Doctor doctor = findDoctor(doctors, readId(in));
                    if (doctor == null) {
                        System.out.println("Doctor not found or invalid ID.");
                        break;
                    }
                    System.out.print("New specialization: ");
                    String specialty = in.hasNextLine() ? in.nextLine() : "";
                    System.out.println(doctor.setSpecialization(specialty) ? "Specialization updated." : "Invalid specialization; unchanged.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
        in.close();
    }
}

