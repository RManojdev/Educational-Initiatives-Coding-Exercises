import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

// Subject in Observer Pattern
public class Room {
    private String name;
    private boolean isOccupied;
    private boolean isBooked;
    private int occupantCount;
    private int maxCapacity;
    private LocalTime bookingStartTime;
    private int bookingDurationMinutes;
    private List<Observer> observers = new ArrayList<>();

    public Room(String name) {
        this.name = name;
        this.isOccupied = false;
        this.isBooked = false;
        this.occupantCount = 0;
        this.maxCapacity = 0;
    }

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    private void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(this);
        }
    }

    public String getName() {
        return name;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public boolean isBooked() {
        return isBooked;
    }

    public void setOccupantCount(int count) {
        this.occupantCount = count;
        if (this.occupantCount >= 2 && !isOccupied) {
            this.isOccupied = true;
            System.out.println(name + " is now occupied by " + occupantCount + " persons.");
            notifyObservers();
        } else if (this.occupantCount == 0 && isOccupied) {
            this.isOccupied = false;
            System.out.println(name + " is now unoccupied.");
            notifyObservers();
        } else if (this.occupantCount < 2 && this.occupantCount > 0) {
             System.out.println(name + " occupancy insufficient to mark as occupied.");
        }
    }

    public void setBooked(boolean booked) {
        isBooked = booked;
    }

    public void book(LocalTime startTime, int durationMinutes) {
        if (isBooked) {
            System.out.println(name + " is already booked. Cannot book.");
            return;
        }
        this.bookingStartTime = startTime;
        this.bookingDurationMinutes = durationMinutes;
        this.isBooked = true;
        System.out.println(name + " booked from " + startTime + " for " + durationMinutes + " minutes.");
    }

    public void cancelBooking() {
        if (!isBooked) {
            System.out.println(name + " is not booked. Cannot cancel booking.");
            return;
        }
        this.isBooked = false;
        this.bookingStartTime = null;
        this.bookingDurationMinutes = 0;
        System.out.println("Booking for " + name + " cancelled successfully.");
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public void setMaxCapacity(int maxCapacity) {
        this.maxCapacity = maxCapacity;
        System.out.println(name + " maximum capacity set to " + maxCapacity + ".");
    }
}