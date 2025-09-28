// Observer in Observer Pattern
public class Light implements Observer {
    private String name;

    public Light(String name) {
        this.name = "Lights for " + name;
    }

    @Override
    public void update(Room room) {
        if (room.isOccupied()) {
            turnOn();
        } else {
            turnOff();
        }
    }

    private void turnOn() {
        System.out.println(name + " turned on.");
    }

    private void turnOff() {
        System.out.println(name + " turned off.");
    }
}