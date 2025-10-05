package DS;



import java.util.ArrayList;
import MODEL.Staff;

public class StaffList {
    private ArrayList<Staff> staffList = new ArrayList<>();

    public void addStaff(Staff staff) {
        staffList.add(staff);
    }

    public void removeStaff(int index) {
        if (index >= 0 && index < staffList.size()) {
            staffList.remove(index);
        }
    }

    public ArrayList<Staff> getAllStaff() {
        return staffList;
    }

    public int getCount() {
        return staffList.size();
    }
}
