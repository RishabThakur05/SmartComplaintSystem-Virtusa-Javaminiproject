package service;

import java.util.HashMap;
import java.util.Map;

public class DepartmentRouter {

    private static final Map<String, String> ROUTES = new HashMap<>();

    static {
        ROUTES.put("Attendance",          "Academic Cell");
        ROUTES.put("Marks",               "Academic Cell");
        ROUTES.put("Exams",               "Academic Cell");
        ROUTES.put("Results",             "Academic Cell");
        ROUTES.put("Course Registration", "Academic Cell");
        ROUTES.put("Timetable",           "Academic Cell");
        ROUTES.put("Faculty",             "Department Coordinator");
        ROUTES.put("Assignments",         "Department Coordinator");
        ROUTES.put("Hostel",              "Hostel Administration");
        ROUTES.put("Water",               "Hostel Administration");
        ROUTES.put("Electricity",         "Hostel Administration");
        ROUTES.put("Cleanliness",         "Hostel Administration");
        ROUTES.put("Mess",                "Mess Committee");
        ROUTES.put("Canteen",             "Mess Committee");
        ROUTES.put("Wi-Fi",               "IT Support");
        ROUTES.put("Library",             "Library Staff");
        ROUTES.put("Transport",           "Transport Department");
        ROUTES.put("Security",            "Campus Security");
    }

    public static String route(String subCategory) {
        return ROUTES.getOrDefault(subCategory, "General Administration");
    }
}
