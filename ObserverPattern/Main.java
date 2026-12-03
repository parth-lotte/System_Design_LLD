package ObserverPattern;

public class Main{
    public static void main(String[] args) {
        YoutubeChannel channel = new YoutbeChannel("TechWorld");
        Subscriber subscriber1 = new Subscriber("Alice");
        Subscriber subscriber2 = new Subscriber("Bob");
        Subscriber subscriber2 = new Subscriber("Joe");

        channel.Subscribe(subscriber1);
        channel.Subscribe(subscriber2);
        channel.Subscribe(subscriber3);
        channel.uploadVideo("Java Programming for Beginners");

        channel.unsubscribe(subscriber2);
        channel.uploadVideo("Advanced Java Concepts");
        
    }
}