package ObserverPattern;

import java.util.ArrayList;
import java.util.List;

public class YoutubeChannel implements Subject {
    private String channelName;
    private List<Observer> subscribers;
    private String latestVideoTitle;

    public YoutubeChannel(String channelName) {
        this.channelName = channelName;
        this.subscribers = new ArrayList<>();
    }

    @Override
    public void Subscribe(Observer observer) {
        subscribers.add(observer);
    }

    @Override
    public void unsubscribe(Observer observer) {
        subscribers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer subscriber : subscribers) {
            subscriber.update(latestVideoTitle);
        }
    }

    public void uploadVideo(String videoTitle) {
        this.latestVideoTitle = videoTitle;
        System.out.println("New video uploaded on " + channelName + ": " + videoTitle);
        notifyObservers();
    }
}
