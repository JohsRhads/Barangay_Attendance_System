package DS;



import java.util.LinkedList;
import MODEL.Event;

public class EventList {
    private LinkedList<Event> eventList = new LinkedList<>();

    public void addEvent(Event event) {
        eventList.add(event);
    }

    public void removeEvent(int index) {
        if (index >= 0 && index < eventList.size()) {
            eventList.remove(index);
        }
    }

    public LinkedList<Event> getAllEvents() {
        return eventList;
    }

    public int getCount() {
        return eventList.size();
    }
}
