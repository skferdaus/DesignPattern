package observer;

import java.util.ArrayList;
import java.util.List;

public class YouTubeChannel implements Subject {

    private final String channelName;
    private final List<Observer> observers = new ArrayList<>();

    public YouTubeChannel(String channelName) {
        this.channelName = channelName;
    }

    @Override
    public void registerObserver(Observer o) {
        observers.add(o);
    }

    @Override
    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers(Video video) {
        for (Observer o : observers) {
            o.update(video);
        }
    }

    // Called after a successful upload (or simulation)
    public void publish(Video video) {
        System.out.println("Channel '" + channelName + "' published new video: " + video.getTitle());
        notifyObservers(video);
    }
}
