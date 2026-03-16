package service;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

/**
 * Stores registered students as studentId -> studentName in data/students.txt
 */
public class StudentStore {

    private static final String FILE_PATH = "data/students.txt";
    private static final Map<String, String> students = new HashMap<>();

    static {
        load();
    }

    /** Returns true if registration succeeded, false if ID already taken by someone else. */
    public static boolean register(String studentId, String studentName) {
        String existingName = students.get(studentId.toLowerCase());

        if (existingName != null) {
            // Same ID, same name = returning student, allow login
            if (existingName.equalsIgnoreCase(studentName)) return true;
            // Same ID, different name = conflict, block it
            System.out.println("  ERROR: Student ID '" + studentId + "' is already registered as '"
                    + existingName + "'. Use a different ID.");
            return false;
        }

        // New student — save them
        students.put(studentId.toLowerCase(), studentName);
        save();
        return true;
    }

    /** Returns the stored name for a given ID, or null if not found. */
    public static String getName(String studentId) {
        return students.get(studentId.toLowerCase());
    }

    private static void load() {
        new File("data").mkdirs();
        File file = new File(FILE_PATH);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    String[] parts = line.split("\\|", 2);
                    if (parts.length == 2)
                        students.put(parts[0].toLowerCase(), parts[1]);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading students: " + e.getMessage());
        }
    }

    private static void save() {
        new File("data").mkdirs();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (Map.Entry<String, String> entry : students.entrySet()) {
                bw.write(entry.getKey() + "|" + entry.getValue());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving students: " + e.getMessage());
        }
    }
}
