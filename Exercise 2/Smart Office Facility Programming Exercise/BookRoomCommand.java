import java.time.LocalTime;

// Command in Command Pattern
public class BookRoomCommand implements ICommand {
    private Room room;
    private LocalTime startTime;
    private int durationMinutes;

    public BookRoomCommand(Room room, LocalTime startTime, int durationMinutes) {
        this.room = room;
        this.startTime = startTime;
        this.durationMinutes = durationMinutes;
    }

    @Override
    public void execute() {
        room.book(startTime, durationMinutes);
    }
}