import java.util.ArrayList;
import java.util.List;

// Singleton Pattern: Ensures a single instance of the office facility.
public class OfficeFacility {
    private static OfficeFacility instance;
    private List<Room> rooms;

    private OfficeFacility() {
        rooms = new ArrayList<>();
    }

    public static synchronized OfficeFacility getInstance() {
        if (instance == null) {
            instance = new OfficeFacility();
        }
        return instance;
    }

    public void configureRooms(int numRooms) {
        if (!rooms.isEmpty()) {
            System.out.println("Office already configured. Cannot reconfigure rooms.");
            return;
        }
        for (int i = 1; i <= numRooms; i++) {
            rooms.add(new Room("Room " + i));
        }
        System.out.println("Office configured with " + numRooms + " meeting rooms:");
        for (Room room : rooms) {
            System.out.println(room.getName());
        }
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public Room getRoom(int roomNumber) {
        if (roomNumber > 0 && roomNumber <= rooms.size()) {
            return rooms.get(roomNumber - 1);
        }
        return null;
    }
}