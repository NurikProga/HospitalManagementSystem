public class AppointmentDetails {
    private final String date;
    private final String time;
    private final String room;

    public AppointmentDetails(String date, String time, String room) {
        this.date = requireNonBlank(date);
        this.time = requireNonBlank(time);
        this.room = requireNonBlank(room);
    }

    private static String requireNonBlank(String value) {
        if (value == null || value.isBlank())
            throw new IllegalArgumentException("Date, time and room must be nonblank");
        return value.trim();
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public String getRoom() {
        return room;
    }

    @Override
    public String toString() {
        return date + " " + time + " in room " + room;
    }
}