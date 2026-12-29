public class AppointmentDetails {
    private String date;
    private String time;
    private String room;

    public AppointmentDetails(String date, String time, String room) {
        this.date = isNonBlank(date) ? date.trim() : "TBD";
        this.time = isNonBlank(time) ? time.trim() : "TBD";
        this.room = isNonBlank(room) ? room.trim() : "TBD";
    }

    private boolean isNonBlank(String value) {
        return value != null && !value.trim().isEmpty();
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
        return "date='" + date + "', time='" + time + "', room='" + room + "'";
    }
}