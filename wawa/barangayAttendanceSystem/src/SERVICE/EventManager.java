package SERVICE;


import DS.EventList;
import MODEL.Event;
import java.util.*;

public class EventManager {
    private EventList eventList = new EventList();

    public void addEvent(Event e) {
        eventList.addEvent(e);
    }

    public LinkedList<Event> getAllEvents() {
        return eventList.getAllEvents();
    }

    public int getEventCount() {
        return eventList.getCount();
    }
}
