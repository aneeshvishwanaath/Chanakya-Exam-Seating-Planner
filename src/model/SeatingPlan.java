package model;

import java.io.Serializable;
import java.util.*;

public class SeatingPlan implements Serializable {
    private List<Student> students;
    private List<Room> rooms;
    private int studentsPerBench = 1; // default
    private Map<String, String> plan = new LinkedHashMap<>(); // seat -> student roll

    public SeatingPlan(List<Student> students, List<Room> rooms) {
        this.students = new ArrayList<>(students);
        this.rooms = rooms;
    }

    public void setStudentsPerBench(int perBench) {
        this.studentsPerBench = perBench;
    }

    public Map<String, String> getPlan() {
        return plan;
    }

    // Print seating plan
    public void printPlan() {
        if (plan.isEmpty()) {
            System.out.println("Seating plan is empty.");
            return;
        }
        for (Map.Entry<String, String> entry : plan.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }

    // ----------------- Enhanced Generate Plan -----------------
    public void generatePlan() {
        plan.clear();

        // Shuffle students for randomness
        Collections.shuffle(students);

        // Group students by department
        Map<String, Queue<Student>> deptMap = new HashMap<>();
        for (Student s : students) {
            deptMap.putIfAbsent(s.getDepartment(), new LinkedList<>());
            deptMap.get(s.getDepartment()).add(s);
        }

        int totalSeats = rooms.stream().mapToInt(Room::getCapacity).sum();
        if (students.size() > totalSeats) {
            System.out.println("Warning: Total students exceed total seats! Some students won't get seats.");
        }

        // Simple round-robin allocation to avoid same-department consecutive seating
        List<Room> roomList = new ArrayList<>(rooms);
        int roomIndex = 0, seatCounter = 1;

        while (!deptMap.values().stream().allMatch(Queue::isEmpty)) {
            for (String dept : deptMap.keySet()) {
                Queue<Student> q = deptMap.get(dept);
                if (q.isEmpty()) continue;

                Student student = q.poll();
                Room room = roomList.get(roomIndex);

                // Create seat key
                String seatKey = room.getRoomId() + "-Seat" + seatCounter;
                plan.put(seatKey, student.getRollNumber());

                seatCounter++;
                if (seatCounter > room.getCapacity()) {
                    seatCounter = 1;
                    roomIndex = (roomIndex + 1) % roomList.size();
                }
            }
        }
    }

    // Display available seats per room
    public void showAvailableSeats() {
        for (Room room : rooms) {
            long occupied = plan.keySet().stream().filter(k -> k.startsWith(room.getRoomId())).count();
            System.out.println(room.getRoomId() + " - Capacity: " + room.getCapacity() + ", Available: " + (room.getCapacity() - occupied));
        }
    }
}
