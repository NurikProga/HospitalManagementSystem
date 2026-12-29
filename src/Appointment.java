public class Appointment {
    private final Patient patient;
    private final Doctor doctor;
    private final AppointmentDetails details;

    public Appointment(Patient patient, Doctor doctor, String date, String time, String room) {
        if (patient == null || doctor == null) throw new IllegalArgumentException("Patient and doctor are required");
        this.patient = patient;
        this.doctor = doctor;
        this.details = new AppointmentDetails(date, time, room);
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public String getDate() {
        return details.getDate();
    }

    public String getTime() {
        return details.getTime();
    }

    public String getRoom() {
        return details.getRoom();
    }

    public void displayInfo() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Appointment{patient=" + patient.identityLabel() + ", doctor=" + doctor.identityLabel() + " (" + doctor.getSpecialization() + "), date=" + getDate() + ", time=" + getTime() + ", room=" + getRoom() + "}";
    }
}