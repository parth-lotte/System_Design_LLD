package ObserverPattern;

public interface Subject {
    void Subscribe(Observer observer);
    void unsubscribe(Observer observer);
    void notifyObservers();
}