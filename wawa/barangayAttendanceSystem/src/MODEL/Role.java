package MODEL;


public class Role {
    private int roleID;
    private String roleName;

    public Role(int roleID, String roleName) {
        this.roleID = roleID;
        this.roleName = roleName;
    }

    public int getRoleID() { return roleID; }
    public String getRoleName() { return roleName; }


    public String toString() {
        return roleName;
    }
}
