package MODEL;



public class Staff {
    private int staffID;
    private String firstName;
    private String middleName;
    private String lastName;
    private String contactNo;
    private String email;

    public Staff(int staffID, String firstName, String middleName, String lastName, String contactNo, String email) {
        this.staffID = staffID;
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.contactNo = contactNo;
        this.email = email;
    }

    public int getStaffID() { return staffID; }
    public String getFullName() { return lastName + ", " + firstName + " " + middleName; }
    public String getContactNo() { return contactNo; }
    public String getEmail() { return email; }

    @Override
    public String toString() {
        return getFullName();
    }
}
