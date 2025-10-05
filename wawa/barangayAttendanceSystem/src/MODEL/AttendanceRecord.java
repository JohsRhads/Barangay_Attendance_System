package MODEL;


import java.time.LocalDate;
import java.time.LocalTime;

public class AttendanceRecord {
    private int attendanceID;
    private Staff staff;
    private Event event;
    private LocalDate date;
    private LocalTime timeIn;
    private LocalTime timeOut;
    private float totalHours;

    public AttendanceRecord(int attendanceID, Staff staff, Event event, LocalDate date, LocalTime timeIn, LocalTime timeOut, float totalHours) {
        this.attendanceID = attendanceID;
        this.staff = staff;
        this.event = event;
        this.date = date;
        this.timeIn = timeIn;
        this.timeOut = timeOut;
        this.totalHours = totalHours;
    }

    public int getAttendanceID() { return attendanceID; }
    public Staff getStaff() { return staff; }
    public Event getEvent() { return event; }
    public LocalDate getDate() { return date; }
    public LocalTime getTimeIn() { return timeIn; }
    public LocalTime getTimeOut() { return timeOut; }
}
