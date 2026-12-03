package ObserverPattern.Examples.WeatherMonitoringSystem;

public interface Observer {
    void update(float temperature, float humidity, float pressure);
}