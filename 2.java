import java.util.*;

class Event {
    private int id;
    private String name;
    private String date;
    private String location;

    public Event(int id, String name, String date, String location) {
        this.id = id;
        this.name = name;
        this.date = date;
        this.location = location;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDate() { return date; }
    public String getLocation() { return location; }

    public void setName(String name) { this.name = name; }
    public void setDate(String date) { this.date = date; }
    public void setLocation(String location) { this.location = location; }

    @Override
    public String toString() {
        return "Event ID: " + id +
               ", Name: " + name +
               ", Date: " + date +
               ", Location: " + location;
    }
}

public class EventManagement {
    private static ArrayList<Event> events = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    private static int eventCounter = 1;

    public static void main(String[] args) {
        boolean exit = false;

        while (!exit) {
            System.out.println("\n--- Event Management System ---");
            System.out.println("1. Add Event");
            System.out.println("2. View Events");
            System.out.println("3. Update Event");
            System.out.println("4. Delete Event");
            System.out.println("5. Exit");

            System.out.print("Choose an option: ");
            int option = Integer.parseInt(scanner.nextLine());

            switch (option) {
                case 1:
                    addEvent();
                    break;
                case 2:
                    viewEvents();
                    break;
                case 3:
                    updateEvent();
                    break;
                case 4:
                    deleteEvent();
                    break;
                case 5:
                    exit = true;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option! Please choose again.");
            }
        }
    }

    private static void addEvent() {
        System.out.print("Enter event name: ");
        String name = scanner.nextLine();
        System.out.print("Enter event date (yyyy-mm-dd): ");
        String date = scanner.nextLine();
        System.out.print("Enter event location: ");
        String location = scanner.nextLine();

        Event event = new Event(eventCounter++, name, date, location);
        events.add(event);
        System.out.println("Event added successfully!");
    }

    private static void viewEvents() {
        if (events.isEmpty()) {
            System.out.println("No events found.");
        } else {
            System.out.println("-- Events List --");
            for (Event event : events) {
                System.out.println(event);
            }
        }
    }

    private static void updateEvent() {
        System.out.print("Enter Event ID to update: ");
        int id = Integer.parseInt(scanner.nextLine());
        Event event = findEventById(id);
        if (event != null) {
            System.out.print("Enter new event name: ");
            String name = scanner.nextLine();
            System.out.print("Enter new event date (yyyy-mm-dd): ");
            String date = scanner.nextLine();
            System.out.print("Enter new event location: ");
            String location = scanner.nextLine();

            event.setName(name);
            event.setDate(date);
            event.setLocation(location);
            System.out.println("Event updated successfully!");
        } else {
            System.out.println("Event not found.");
        }
    }

    private static void deleteEvent() {
        System.out.print("Enter Event ID to delete: ");
        int id = Integer.parseInt(scanner.nextLine());
        Event event = findEventById(id);
        if (event != null) {
            events.remove(event);
            System.out.println("Event deleted successfully!");
        } else {
            System.out.println("Event not found.");
        }
    }

    private static Event findEventById(int id) {
        for (Event event : events) {
            if (event.getId() == id) {
                return event;
            }
        }
        return null;
    }
}