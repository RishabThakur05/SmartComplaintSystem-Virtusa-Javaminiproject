package service;

import model.Complaint;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ReportGenerator {

    public static void printDashboard(ComplaintService service) {
        System.out.println("\n--- DASHBOARD SUMMARY ---");
        System.out.println("Total Complaints : " + service.getAll().size());
        System.out.println("Pending          : " + service.countByStatus(Complaint.STATUS_PENDING));
        System.out.println("In Progress      : " + service.countByStatus(Complaint.STATUS_IN_PROGRESS));
        System.out.println("Resolved         : " + service.countByStatus(Complaint.STATUS_RESOLVED));
        System.out.println("Rejected         : " + service.countByStatus(Complaint.STATUS_REJECTED));
        System.out.println("Reopened         : " + service.countByStatus(Complaint.STATUS_REOPENED));
        System.out.println("Academic         : " + service.countByCategory("Academic"));
        System.out.println("Non-Academic     : " + service.countByCategory("Non-Academic"));
    }

    public static void printCategoryWise(ComplaintService service) {
        String[] subs = {
            "Attendance", "Marks", "Exams", "Timetable", "Faculty",
            "Assignments", "Results", "Course Registration",
            "Hostel", "Mess", "Transport", "Library", "Canteen",
            "Wi-Fi", "Electricity", "Water", "Cleanliness", "Security"
        };
        System.out.println("\n--- CATEGORY-WISE COUNT ---");
        for (String sub : subs) {
            long cnt = service.countBySubCategory(sub);
            if (cnt > 0) System.out.printf("  %-22s : %d%n", sub, cnt);
        }
    }

    public static void printDepartmentWise(ComplaintService service) {
        String[] depts = {
            "Academic Cell", "Department Coordinator", "Hostel Administration",
            "Mess Committee", "IT Support", "Library Staff",
            "Transport Department", "Campus Security", "General Administration"
        };
        System.out.println("\n--- DEPARTMENT-WISE COUNT ---");
        for (String dept : depts) {
            long cnt = service.countByDepartment(dept);
            if (cnt > 0) System.out.printf("  %-30s : %d%n", dept, cnt);
        }
    }

    public static void generateTextReport(ComplaintService service) {
        new File("data").mkdirs();
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String filename  = "data/report_" + timestamp + ".txt";

        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            pw.println("=================================================");
            pw.println("   SMART STUDENT COMPLAINT MANAGEMENT SYSTEM");
            pw.println("   Report: " + LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            pw.println("=================================================");
            pw.println("Total    : " + service.getAll().size());
            pw.println("Pending  : " + service.countByStatus(Complaint.STATUS_PENDING));
            pw.println("Resolved : " + service.countByStatus(Complaint.STATUS_RESOLVED));
            pw.println("-------------------------------------------------");
            for (Complaint c : service.getAll()) {
                pw.println(c.toString());
            }
            pw.println("=================================================");
            System.out.println("Report saved to: " + filename);
        } catch (IOException e) {
            System.out.println("Error generating report: " + e.getMessage());
        }
    }
}
