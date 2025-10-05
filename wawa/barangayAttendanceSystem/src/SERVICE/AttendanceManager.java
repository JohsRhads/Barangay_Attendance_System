package SERVICE;



import DS.*;
import MODEL.*;
import java.util.*;

public class AttendanceManager {
    private StaffList staffList = new StaffList();
    private EventList eventList = new EventList();
    private AttendanceQueue queue = new AttendanceQueue();
    private UndoStack undoStack = new UndoStack();
    private ArrayList<AttendanceRecord> attendanceRecords = new ArrayList<>();

    // Add staff
    public void addStaff(Staff s) {
        staffList.addStaff(s);
        undoStack.pushAction("Added Staff: " + s.getFullName());
    }

    // Add event
    public void addEvent(Event e) {
        eventList.addEvent(e);
        undoStack.pushAction("Added Event: " + e.getEventName());
    }

    // Queue staff for attendance
    public void queueStaff(Staff s) {
        queue.enqueue(s);
        undoStack.pushAction("Queued Staff: " + s.getFullName());
    }

    // Mark attendance (staff time in)
    public AttendanceRecord markAttendance(Event e) {
        if (queue.isEmpty()) return null;
        Staff s = queue.dequeue();

        AttendanceRecord record = new AttendanceRecord(
                attendanceRecords.size() + 1,
                s,
                e,
                java.time.LocalDate.now(),
                java.time.LocalTime.now(),
                null,
                0
        );

        attendanceRecords.add(record);
        undoStack.pushAction("Marked attendance for: " + s.getFullName());
        return record;
    }

    // Undo last action
    public String undoLastAction() {
        return undoStack.undoAction();
    }

    public List<AttendanceRecord> getAttendanceRecords() {
        return attendanceRecords;
    }

    public List<Staff> getAllStaff() {
        return staffList.getAllStaff();
    }

    public List<Event> getAllEvents() {
        return eventList.getAllEvents();
    }
}
