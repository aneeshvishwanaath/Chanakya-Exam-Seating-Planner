import java.util.*;
import model.Room;
import model.SeatingPlan;
import model.Student;
import util.FileUtil;

public class ChanakyaApp {
    private static Scanner sc = new Scanner(System.in);
    private static List<Student> students = new ArrayList<>();
    private static List<Room> rooms = new ArrayList<>();
    private static SeatingPlan seatingPlan;

    public static void main(String[] args) {
        int choice;
        do {
            showMenu();
            while (!sc.hasNextInt()) {
                System.out.println("Enter a valid number!");
                sc.next();
            }
            choice = sc.nextInt();
            sc.nextLine(); // Consume newline
            switch (choice) {
                case 1: addStudent(); break;
                case 2: addRoom(); break;
                case 3: generateSeatingPlan(); break;
                case 4: viewSeatingPlan(); break;
                case 5: saveData(); break;
                case 6: loadData(); break;
                case 7:
                if (seatingPlan == null) {
                    System.out.println("Generate seating plan first!");
                } else {
                    FileUtil.exportSeatingPlanToText(seatingPlan, "SeatingPlan.txt");
                }
                break;
                case 8:
                if (seatingPlan == null) {
                    System.out.println("Generate seating plan first!");
                } else {
                    FileUtil.exportSeatingPlanToCSV(seatingPlan, "SeatingPlan.csv");
                }
                break;
                case 9:
                if (seatingPlan == null) {
                    System.out.println("Generate seating plan first!");
                } else {
                    seatingPlan.showAvailableSeats();
                }
                break;
                case 0: System.out.println("Exiting Chanakya..."); break;
                default: System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 0);
    }

    private static void showMenu() {
        System.out.println("\n--- Chanakya: Strategic Seating ---");
        System.out.println("1. Add Student(s)");
        System.out.println("2. Add Room(s)");
        System.out.println("3. Generate Seating Plan");
        System.out.println("4. View Seating Plan");
        System.out.println("5. Save Students, Rooms, and Plan");
        System.out.println("6. Load Students and Rooms");
        System.out.println("7. Export Seating Plan to Text");
        System.out.println("8. Export Seating Plan to CSV");
        System.out.println("9. Show Available Seats Per Room");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void addStudent() {
        System.out.println("\nEnter students (comma-separated, format Roll-Department): ");
        String input = sc.nextLine();
        String[] entries = input.split(",");
        for (String entry : entries) {
            String[] parts = entry.trim().split("-");
            if (parts.length == 2) {
                students.add(new Student(parts[0].trim(), parts[1].trim()));
            } else {
                System.out.println("Invalid format: " + entry);
            }
        }
        System.out.println("Students added successfully!");
    }

    private static void addRoom() {
        System.out.println("\nEnter rooms (comma-separated, format RoomID-Capacity): ");
        String input = sc.nextLine();
        String[] entries = input.split(",");
        for (String entry : entries) {
            String[] parts = entry.trim().split("-");
            try {
                if (parts.length == 2) {
                    String roomId = parts[0].trim();
                    int capacity = Integer.parseInt(parts[1].trim());
                    rooms.add(new Room(roomId, capacity));
                } else {
                    System.out.println("Invalid format: " + entry);
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid capacity: " + parts[1]);
            }
        }
        System.out.println("Rooms added successfully!");
    }

    private static void generateSeatingPlan() {
        if (students.isEmpty() || rooms.isEmpty()) {
            System.out.println("Add students and rooms first!");
            return;
        }
        seatingPlan = new SeatingPlan(students, rooms);

        System.out.print("Enter number of students per bench: ");
        while (!sc.hasNextInt()) {
            System.out.println("Enter a valid number!");
            sc.next();
        }
        int perBench = sc.nextInt();
        sc.nextLine(); // consume newline
        seatingPlan.setStudentsPerBench(perBench);

        seatingPlan.generatePlan();
        System.out.println("Seating plan generated successfully!");
    }

    private static void viewSeatingPlan() {
        if (seatingPlan == null) {
            System.out.println("No seating plan generated yet!");
            return;
        }
        seatingPlan.printPlan();
    }

    private static void saveData() {
        FileUtil.saveListToFile(students, "students.dat");
        FileUtil.saveListToFile(rooms, "rooms.dat");
        if (seatingPlan != null) {
            FileUtil.saveObjectToFile(seatingPlan, "seatingPlan.dat");
        }
        System.out.println("All data saved successfully!");
    }

    private static void loadData() {
        List<Student> loadedStudents = FileUtil.loadListFromFile("students.dat");
        if (loadedStudents != null) students = loadedStudents;

        List<Room> loadedRooms = FileUtil.loadListFromFile("rooms.dat");
        if (loadedRooms != null) rooms = loadedRooms;

        SeatingPlan loadedPlan = (SeatingPlan) FileUtil.loadObjectFromFile("seatingPlan.dat");
        if (loadedPlan != null) seatingPlan = loadedPlan;

        System.out.println("Data loaded successfully!");
    }
}
