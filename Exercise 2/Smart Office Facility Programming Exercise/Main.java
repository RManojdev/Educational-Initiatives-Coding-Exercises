import java.time.LocalTime;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        OfficeFacility office = OfficeFacility.getInstance();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the Smart Office Facility Management System!");
        System.out.println("Please configure the number of meeting rooms.");

        while (true) {
            System.out.print("Enter command: ");
            String input = scanner.nextLine();
            String[] parts = input.split(" ");
            String command = parts[0].toLowerCase();

            switch (command) {
                case "config":
                    if (parts.length >= 2 && parts[1].equalsIgnoreCase("room")) {
                        try {
                            int numRooms = Integer.parseInt(parts[2]);
                            if (numRooms > 0) {
                                office.configureRooms(numRooms);
                            } else {
                                System.out.println("Invalid number of rooms. Must be greater than 0.");
                            }
                        } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
                            System.out.println("Invalid command format. Use: config room <number>");
                        }
                    } else if (parts.length >= 3 && parts[1].equalsIgnoreCase("capacity")) {
                        try {
                            int roomNumber = Integer.parseInt(parts[2]);
                            int capacity = Integer.parseInt(parts[3]);
                            if (roomNumber > 0 && roomNumber <= office.getRooms().size()) {
                                if (capacity > 0) {
                                    ICommand setCapacityCommand = new SetMaxCapacityCommand(office.getRoom(roomNumber), capacity);
                                    setCapacityCommand.execute();
                                } else {
                                    System.out.println("Invalid capacity. Must be greater than 0.");
                                }
                            } else {
                                System.out.println("Room not found.");
                            }
                        } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
                            System.out.println("Invalid command format. Use: config capacity <room_number> <capacity>");
                        }
                    } else {
                        System.out.println("Invalid config command. Use 'config room <number>' or 'config capacity <room_number> <capacity>'");
                    }
                    break;

                case "book":
                    try {
                        int roomNumber = Integer.parseInt(parts[2]);
                        LocalTime startTime = LocalTime.parse(parts[3]);
                        int duration = Integer.parseInt(parts[4]);
                        ICommand bookCommand = new BookRoomCommand(office.getRoom(roomNumber), startTime, duration);
                        bookCommand.execute();
                    } catch (NumberFormatException | ArrayIndexOutOfBoundsException | java.time.format.DateTimeParseException e) {
                        System.out.println("Invalid command format. Use: book room <room_number> <start_time> <duration_minutes>");
                    }
                    break;

                case "cancel":
                    try {
                        int roomNumber = Integer.parseInt(parts[2]);
                        ICommand cancelCommand = new CancelBookingCommand(office.getRoom(roomNumber));
                        cancelCommand.execute();
                    } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
                        System.out.println("Invalid command format. Use: cancel room <room_number>");
                    }
                    break;

                case "add":
                    if (parts.length >= 3 && parts[1].equalsIgnoreCase("occupant")) {
                        try {
                            int roomNumber = Integer.parseInt(parts[2]);
                            int count = Integer.parseInt(parts[3]);
                            ICommand addOccupantCommand = new AddOccupantCommand(office.getRoom(roomNumber), count);
                            addOccupantCommand.execute();
                        } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
                            System.out.println("Invalid command format. Use: add occupant <room_number> <count>");
                        }
                    } else {
                        System.out.println("Invalid add command. Use: add occupant <room_number> <count>");
                    }
                    break;
                    
                case "exit":
                    System.out.println("Exiting application.");
                    return;

                default:
                    System.out.println("Unknown command. Available commands: config, book, cancel, add, exit");
                    break;
            }
        }
    }
}