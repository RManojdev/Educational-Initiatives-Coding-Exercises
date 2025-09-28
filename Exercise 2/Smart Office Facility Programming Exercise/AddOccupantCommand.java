// Command in Command Pattern
public class AddOccupantCommand implements ICommand {
    private Room room;
    private int count;

    public AddOccupantCommand(Room room, int count) {
        this.room = room;
        this.count = count;
    }

    @Override
    public void execute() {
        room.setOccupantCount(count);
    }
}