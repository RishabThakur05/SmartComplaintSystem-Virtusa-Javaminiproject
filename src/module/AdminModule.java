package module;

import model.Complaint;
import service.ComplaintService;
import service.ReportGenerator;
import util.InputHelper;

import java.util.List;

public class AdminModule {

    private static final String PASSWORD = "rishab@2003";
    private final ComplaintService service;

    public AdminModule(ComplaintService service) {
        this.service = service;
    }

    public void menu() {
        String pwd;
        java.io.Console console = System.console();
        if (console != null) {
            // Masks input — password won't show on screen
            char[] pwdChars = console.readPassword("Admin Password: ");
            pwd = new String(pwdChars);
        } else {
            // Fallback for IDEs where console is null (input still works, just not masked)
            pwd = InputHelper.readString("Admin Password: ");
        }
        if (!pwd.equals(PASSWORD)) {
            System.out.println("Wrong password.");
            return;
        }

        boolean running = true;
        while (running) {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1.  View All Complaints");
            System.out.println("2.  Search by Complaint ID");
            System.out.println("3.  Search by Student Name");
            System.out.println("4.  Filter by Category");
            System.out.println("5.  Filter by Subcategory");
            System.out.println("6.  Filter by Status");
            System.out.println("7.  Update Complaint Status");
            System.out.println("8.  Assign Department");
            System.out.println("9.  Add Resolution Note");
            System.out.println("10. Delete Complaint");
            System.out.println("11. Dashboard Summary");
            System.out.println("12. Category-wise Count");
            System.out.println("13. Department-wise Count");
            System.out.println("14. Generate Text Report");
            System.out.println("0.  Back");

            int choice = InputHelper.readInt("Choose: ", 0, 14);
            switch (choice) {
                case 1  -> printList(service.getAll(), "All Complaints");
                case 2  -> searchById();
                case 3  -> searchByName();
                case 4  -> filterByCategory();
                case 5  -> filterBySub();
                case 6  -> filterByStatus();
                case 7  -> updateStatus();
                case 8  -> assignDept();
                case 9  -> addResolution();
                case 10 -> deleteComplaint();
                case 11 -> ReportGenerator.printDashboard(service);
                case 12 -> ReportGenerator.printCategoryWise(service);
                case 13 -> ReportGenerator.printDepartmentWise(service);
                case 14 -> ReportGenerator.generateTextReport(service);
                case 0  -> running = false;
            }
        }
    }

    private void searchById() {
        Complaint c = service.findById(InputHelper.readString("Complaint ID: "));
        if (c == null) System.out.println("Not found.");
        else System.out.println(c);
    }

    private void searchByName() {
        printList(service.searchByName(InputHelper.readString("Student name: ")), "Search Results");
    }

    private void filterByCategory() {
        System.out.println("1. Academic   2. Non-Academic");
        String cat = InputHelper.readInt("Choose: ", 1, 2) == 1 ? "Academic" : "Non-Academic";
        printList(service.filterByCategory(cat), cat);
    }

    private void filterBySub() {
        printList(service.filterBySubCategory(InputHelper.readString("Subcategory: ")), "Results");
    }

    private void filterByStatus() {
        printList(service.filterByStatus(InputHelper.chooseStatus()), "Results");
    }

    private void updateStatus() {
        String id = InputHelper.readString("Complaint ID: ");
        String status = InputHelper.chooseStatus();
        System.out.println(service.updateStatus(id, status) ? "Status updated." : "Not found.");
    }

    private void assignDept() {
        String id   = InputHelper.readString("Complaint ID: ");
        String dept = InputHelper.readString("New Department: ");
        System.out.println(service.assignDepartment(id, dept) ? "Department assigned." : "Not found.");
    }

    private void addResolution() {
        String id   = InputHelper.readString("Complaint ID: ");
        String note = InputHelper.readString("Resolution note: ");
        System.out.println(service.resolve(id, note) ? "Resolved." : "Not found.");
    }

    private void deleteComplaint() {
        String id      = InputHelper.readString("Complaint ID: ");
        String confirm = InputHelper.readString("Confirm delete? (yes/no): ");
        if (confirm.equalsIgnoreCase("yes"))
            System.out.println(service.delete(id) ? "Deleted." : "Not found.");
    }

    private void printList(List<Complaint> list, String title) {
        System.out.println("\n--- " + title + " (" + list.size() + ") ---");
        if (list.isEmpty()) System.out.println("No complaints found.");
        else for (Complaint c : list) System.out.println(c);
    }
}
