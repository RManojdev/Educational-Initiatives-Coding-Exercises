import java.util.ArrayList;
import java.util.List;

// The Subject interface (the "thing being observed")
interface Subject {
    void registerObserver(Observer o);
    void removeObserver(Observer o);
    void notifyObservers();
}

// The Observer interface (the "observer")
interface Observer {
    void update(float temperature, float humidity, float pressure);
}

// The concrete Subject
class WeatherStation implements Subject {
    private List<Observer> observers;
    private float temperature;
    private float humidity;
    private float pressure;

    public WeatherStation() {
        observers = new ArrayList<>();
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
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(temperature, humidity, pressure);
        }
    }

    public void setMeasurements(float temperature, float humidity, float pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        measurementsChanged();
    }

    public void measurementsChanged() {
        notifyObservers();
    }
}

// Concrete Observer classes
class CurrentConditionsDisplay implements Observer {
    private float temperature;
    private float humidity;
    private Subject weatherStation;

    public CurrentConditionsDisplay(Subject weatherStation) {
        this.weatherStation = weatherStation;
        weatherStation.registerObserver(this);
    }

    @Override
    public void update(float temperature, float humidity, float pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
        display();
    }

    public void display() {
        System.out.println("Current conditions: " + temperature + "F degrees and " + humidity + "% humidity");
    }
}

class StatisticsDisplay implements Observer {
    private float maxTemp;
    private float minTemp;
    private Subject weatherStation;

    public StatisticsDisplay(Subject weatherStation) {
        this.weatherStation = weatherStation;
        weatherStation.registerObserver(this);
    }

    @Override
    public void update(float temperature, float humidity, float pressure) {
        // Simple logic for demonstration
        if (temperature > maxTemp) {
            maxTemp = temperature;
        }
        minTemp = (minTemp == 0) ? temperature : Math.min(minTemp, temperature);
        display();
    }

    public void display() {
        System.out.println("Statistics: Max temp: " + maxTemp + "F, Min temp: " + minTemp + "F");
    }
}

// Main class to demonstrate the pattern
public class ObserverPattern {
    public static void main(String[] args) {
        WeatherStation weatherStation = new WeatherStation();

        // Register observers
        CurrentConditionsDisplay currentDisplay = new CurrentConditionsDisplay(weatherStation);
        StatisticsDisplay statisticsDisplay = new StatisticsDisplay(weatherStation);

        // Simulate new weather data
        System.out.println("First update:");
        weatherStation.setMeasurements(80, 65, 30.4f);
        System.out.println("\nSecond update:");
        weatherStation.setMeasurements(82, 70, 29.2f);
        System.out.println("\nThird update:");
        weatherStation.setMeasurements(78, 90, 29.2f);
    }
}