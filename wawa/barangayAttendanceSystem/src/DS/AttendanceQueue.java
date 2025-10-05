package DS;



import java.util.LinkedList;
import java.util.Queue;
import MODEL.Staff;

public class AttendanceQueue {
    private Queue<Staff> attendanceQueue = new LinkedList<>();

    public void enqueue(Staff staff) {
        attendanceQueue.add(staff);
    }

    public Staff dequeue() {
        return attendanceQueue.poll(); // Removes first in line
    }

    public Staff peek() {
        return attendanceQueue.peek(); // See who’s next
    }

    public boolean isEmpty() {
        return attendanceQueue.isEmpty();
    }

    public int getSize() {
        return attendanceQueue.size();
    }
}
