package MODEL;




public class Admin {
    private int adminID;
    private String name;
    private boolean monitoringAccess;

    public Admin(int adminID, String name, boolean monitoringAccess) {
        this.adminID = adminID;
        this.name = name;
        this.monitoringAccess = monitoringAccess;
    }

    public String getName() { return name; }
    public boolean hasMonitoringAccess() { return monitoringAccess; }
}
