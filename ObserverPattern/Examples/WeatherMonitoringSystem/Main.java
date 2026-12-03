package ObserverPattern.Examples.WeatherMonitoringSystem;

public class Main{
    public static void main(String[] args) {

        WeatherStation weatherStation = new WeatherStation();
        MobileDisplay mobileDisplay = new MobileDisplay();
        DesktopDisplay desktopDisplay = new DesktopDisplay();
        TvDisplay tvDisplay = new TvDisplay();

        weatherStation.registerObserver(mobileDisplay);
        weatherStation.registerObserver(desktopDisplay);
        weatherStation.registerObserver(tvDisplay);

        weatherStation.setMeasurements(25.0f, 65.0f, 1013.0f);
        weatherStation.removeObserver(desktopDisplay);
        weatherStation.setMeasurements(28.0f, 70.0f, 1010.0f);
        
    }
}
