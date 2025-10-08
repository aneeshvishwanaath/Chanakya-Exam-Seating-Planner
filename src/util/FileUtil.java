package util;

import model.SeatingPlan;

import java.io.*;
import java.util.List;
import java.util.Map;

public class FileUtil {

    // ------------------- Save / Load List of Objects -------------------

    // Save a List of objects (e.g., Students or Rooms) to a file
    public static <T> void saveListToFile(List<T> list, String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(list);
        } catch (IOException e) {
            System.out.println("Error saving list to file: " + e.getMessage());
        }
    }

    // Load a List of objects from a file
    @SuppressWarnings("unchecked")
    public static <T> List<T> loadListFromFile(String filename) {
        File file = new File(filename);
        if (!file.exists()) return null;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            return (List<T>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading list from file: " + e.getMessage());
            return null;
        }
    }

    // ------------------- Save / Load Single Object -------------------

    // Save a single object (e.g., SeatingPlan) to a file
    public static void saveObjectToFile(Object obj, String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(obj);
        } catch (IOException e) {
            System.out.println("Error saving object to file: " + e.getMessage());
        }
    }

    // Load a single object from a file
    public static Object loadObjectFromFile(String filename) {
        File file = new File(filename);
        if (!file.exists()) return null;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            return ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading object from file: " + e.getMessage());
            return null;
        }
    }

    // ------------------- Export SeatingPlan -------------------

    // Export SeatingPlan to Text File
    public static void exportSeatingPlanToText(SeatingPlan plan, String filename) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            pw.println("---- Seating Plan ----");
            for (Map.Entry<String, String> entry : plan.getPlan().entrySet()) {
                pw.println(entry.getKey() + ": " + entry.getValue());
            }
            System.out.println("Seating plan exported to text file: " + filename);
        } catch (IOException e) {
            System.out.println("Error exporting seating plan: " + e.getMessage());
        }
    }

    // Export SeatingPlan to CSV File
    public static void exportSeatingPlanToCSV(SeatingPlan plan, String filename) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            pw.println("Seat,Student Roll Number");
            for (Map.Entry<String, String> entry : plan.getPlan().entrySet()) {
                pw.println(entry.getKey() + "," + entry.getValue());
            }
            System.out.println("Seating plan exported to CSV file: " + filename);
        } catch (IOException e) {
            System.out.println("Error exporting seating plan: " + e.getMessage());
        }
    }
}
