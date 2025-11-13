import java.util.ArrayList;
import java.util.List;

public class YouTubeChannel implements Subject {

    List<Observer> observers = new ArrayList<>();

    @Override
    public void subscribe(Observer ob) {
        this.observers.add(ob);
    }
    @Override
    public void unsubscribe(Observer ob) {
        this.observers.remove(ob);
    }
    @Override
    public void notifyChanges(String title) {
        for (Observer ob : this.observers) {
            ob.notified(title);
        }
    }

    
}
