package SERVICE;


import DS.StaffList;
import MODEL.Staff;
import java.util.*;

public class StaffManager {
    private StaffList staffList = new StaffList();

    public void addStaff(Staff s) {
        staffList.addStaff(s);
    }

    public ArrayList<Staff> getAllStaff() {
        return staffList.getAllStaff();
    }

    public int getStaffCount() {
        return staffList.getCount();
    }
}
