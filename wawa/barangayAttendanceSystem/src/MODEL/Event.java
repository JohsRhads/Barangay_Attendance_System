package MODEL;



public class Event {
    private int eventID;
    private String eventName;
    private String day;
    private String startTime;
    private String endTime;

    public Event(int eventID, String eventName, String day, String startTime, String endTime) {
        this.eventID = eventID;
        this.eventName = eventName;
        this.day = day;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public int getEventID() { return eventID; }
    public String getEventName() { return eventName; }
    public String getDay() { return day; }
}
