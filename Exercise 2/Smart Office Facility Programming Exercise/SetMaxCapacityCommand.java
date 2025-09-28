// Command in Command Pattern
public class SetMaxCapacityCommand implements ICommand {
    private Room room;
    private int capacity;

    public SetMaxCapacityCommand(Room room, int capacity) {
        this.room = room;
        this.capacity = capacity;
    }

    @Override
    public void execute() {
        room.setMaxCapacity(capacity);
    }
}