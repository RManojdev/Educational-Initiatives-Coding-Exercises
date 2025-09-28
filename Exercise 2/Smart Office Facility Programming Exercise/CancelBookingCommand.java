// Command in Command Pattern
public class CancelBookingCommand implements ICommand {
    private Room room;

    public CancelBookingCommand(Room room) {
        this.room = room;
    }

    @Override
    public void execute() {
        room.cancelBooking();
    }
}