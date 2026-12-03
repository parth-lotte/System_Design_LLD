package ObserverPattern;

public class Main {
    public static void main(String[] args) {
        YoutubeChannel channel = new YoutubeChannel("Design Patterns");
        Observer alice = new Subscriber("Alice");
        Observer bob = new Subscriber("Bob");

        channel.Subscribe(alice);
        channel.Subscribe(bob);
        channel.uploadVideo("Observer Pattern");

        channel.unsubscribe(bob);
        channel.uploadVideo("Strategy Pattern");
    }
}
