package MODEL;



public class UserAccount {
    private int accountID;
    private String username;
    private String password;
    private Role role;
    private Staff staff;

    public UserAccount(int accountID, String username, String password, Role role, Staff staff) {
        this.accountID = accountID;
        this.username = username;
        this.password = password;
        this.role = role;
        this.staff = staff;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public Role getRole() { return role; }
    public Staff getStaff() { return staff; }
}
