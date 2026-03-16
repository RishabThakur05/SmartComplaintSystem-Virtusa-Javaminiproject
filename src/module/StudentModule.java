package module;

import model.Complaint;
import service.ComplaintService;
import service.StudentStore;
import util.InputHelper;

import java.util.List;

public class StudentModule {

    private static final String[] ACADEMIC_SUBS = {
        "Attendance", "Marks", "Exams", "Timetable",
        "Faculty", "Assignments", "Results", "Course Registration"
    };

    private static final String[] NON_ACADEMIC_SUBS = {
        "Hostel", "Mess", "Transport", "Library",
        "Canteen", "Wi-Fi", "Electricity", "Water", "Cleanliness", "Security"
    };

    private final ComplaintService service;

    public StudentModule(ComplaintService service) {
        this.service = service;
    }

    public void menu() {
        String studentId   = InputHelper.readString("Enter your Student ID : ");
        String studentName;

        String existingName = StudentStore.getName(studentId);
        if (existingName != null) {
            // Known ID — use the stored name, no need to ask
            studentName = existingName;
            System.out.println("Welcome back, " + studentName + "!");
        } else {
            // New student — ask for name and register
            studentName = InputHelper.readString("Enter your Name       : ");
            if (!StudentStore.register(studentId, studentName)) {
                return;  // error message already printed inside StudentStore
            }
            System.out.println("Registered successfully. Welcome, " + studentName + "!");
        }

        boolean running = true;
        while (running) {
            System.out.println("\n--- STUDENT MENU ---");
            System.out.println("1. Register Complaint");
            System.out.println("2. View My Complaints");
            System.out.println("3. Track Complaint Status");
            System.out.println("4. Update Complaint (Pending only)");
            System.out.println("5. Delete Complaint");
            System.out.println("6. Reopen Complaint");
            System.out.println("7. Give Feedback (Resolved only)");
            System.out.println("0. Back to Main Menu");

            int choice = InputHelper.readInt("Choose: ", 0, 7);
            switch (choice) {
                case 1 -> register(studentId, studentName);
                case 2 -> viewMine(studentId);
                case 3 -> trackStatus();
                case 4 -> update(studentId);
                case 5 -> delete(studentId);
                case 6 -> reopen(studentId);
                case 7 -> feedback(studentId);
                case 0 -> running = false;
            }
        }
    }

    private void register(String studentId, String studentName) {
        System.out.println("\n1. Academic   2. Non-Academic   0. Back");
        int catChoice = InputHelper.readInt("Choose category: ", 0, 2);
        if (catChoice == 0) return;

        String mainCategory;
        String[] subs;
        if (catChoice == 1) {
            mainCategory = "Academic";
            subs = ACADEMIC_SUBS;
        } else {
            mainCategory = "Non-Academic";
            subs = NON_ACADEMIC_SUBS;
        }

        System.out.println("Subcategories:");
        for (int i = 0; i < subs.length; i++)
            System.out.println((i + 1) + ". " + subs[i]);
        System.out.println("0. Back");

        int subChoice = InputHelper.readInt("Choose subcategory: ", 0, subs.length);
        if (subChoice == 0) return;

        String subCategory = subs[subChoice - 1];
        String description = InputHelper.readString("Description (or type 0 to cancel): ");
        if (description.equals("0")) return;

        Complaint c = service.register(studentId, studentName, mainCategory, subCategory, description);
        System.out.println("Complaint registered! ID: " + c.getComplaintId());
        System.out.println("Assigned to: " + c.getAssignedDepartment());
    }

    private void viewMine(String studentId) {
        List<Complaint> list = service.getByStudent(studentId);
        if (list.isEmpty()) { System.out.println("No complaints found."); return; }
        for (Complaint c : list) System.out.println(c);
    }

    private void trackStatus() {
        String id = InputHelper.readString("Enter Complaint ID (or 0 to cancel): ");
        if (id.equals("0")) return;
        Complaint c = service.findById(id);
        if (c == null) { System.out.println("Not found."); return; }
        System.out.println("Status     : " + c.getStatus());
        System.out.println("Department : " + c.getAssignedDepartment());
        System.out.println("Resolution : " + (c.getResolutionNote().isEmpty() ? "N/A" : c.getResolutionNote()));
    }

    private void update(String studentId) {
        String id = InputHelper.readString("Enter Complaint ID (or 0 to cancel): ");
        if (id.equals("0")) return;
        Complaint c = service.findById(id);
        if (c == null) { System.out.println("Not found."); return; }
        if (!c.getStudentId().equalsIgnoreCase(studentId)) { System.out.println("Access denied."); return; }
        String desc = InputHelper.readString("New description (or 0 to cancel): ");
        if (desc.equals("0")) return;
        boolean ok = service.updateDescription(id, desc);
        System.out.println(ok ? "Updated." : "Only Pending complaints can be updated.");
    }

    private void delete(String studentId) {
        String id = InputHelper.readString("Enter Complaint ID (or 0 to cancel): ");
        if (id.equals("0")) return;
        Complaint c = service.findById(id);
        if (c == null) { System.out.println("Not found."); return; }
        if (!c.getStudentId().equalsIgnoreCase(studentId)) { System.out.println("Access denied."); return; }
        String confirm = InputHelper.readString("Confirm delete? (yes/no): ");
        if (confirm.equalsIgnoreCase("yes")) {
            service.delete(id);
            System.out.println("Deleted.");
        } else {
            System.out.println("Cancelled.");
        }
    }

    private void reopen(String studentId) {
        String id = InputHelper.readString("Enter Complaint ID (or 0 to cancel): ");
        if (id.equals("0")) return;
        Complaint c = service.findById(id);
        if (c == null) { System.out.println("Not found."); return; }
        if (!c.getStudentId().equalsIgnoreCase(studentId)) { System.out.println("Access denied."); return; }
        boolean ok = service.reopen(id);
        System.out.println(ok ? "Complaint reopened." : "Only Resolved or Rejected complaints can be reopened.");
    }

    private void feedback(String studentId) {
        String id = InputHelper.readString("Enter Complaint ID (or 0 to cancel): ");
        if (id.equals("0")) return;
        Complaint c = service.findById(id);
        if (c == null) { System.out.println("Not found."); return; }
        if (!c.getStudentId().equalsIgnoreCase(studentId)) { System.out.println("Access denied."); return; }
        String fb = InputHelper.readString("Your feedback (or 0 to cancel): ");
        if (fb.equals("0")) return;
        boolean ok = service.addFeedback(id, fb);
        System.out.println(ok ? "Feedback submitted." : "Only Resolved complaints can receive feedback.");
    }
}
