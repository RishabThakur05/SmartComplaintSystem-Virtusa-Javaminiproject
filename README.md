# Smart Student Complaint Management System

A CLI-based student grievance system built with Core Java. Students can register and track complaints, admins can manage and resolve them. All data is saved to local files so nothing is lost between sessions.

---

## Project Structure

```
SmartComplaintSystem/
├── src/
│   ├── Main.java                      # Entry point
│   ├── model/
│   │   └── Complaint.java             # Complaint data model
│   ├── service/
│   │   ├── ComplaintService.java      # Core CRUD logic
│   │   ├── DepartmentRouter.java      # Auto-routes complaints to departments
│   │   ├── FileHandler.java           # Reads/writes complaints.txt
│   │   ├── ReportGenerator.java       # Dashboard and report generation
│   │   └── StudentStore.java          # Manages unique student IDs
│   ├── module/
│   │   ├── StudentModule.java         # Student menu flows
│   │   └── AdminModule.java           # Admin menu flows
│   └── util/
│       └── InputHelper.java           # Console input helpers
└── data/                              # Auto-created at runtime (gitignored)
    ├── complaints.txt
    ├── students.txt
    └── report_<timestamp>.txt
```

---

## How to Run

Navigate into the `src` folder and run:

```cmd
javac -sourcepath . Main.java
java Main
```

No external libraries or build tools needed — pure Core Java.

---

## Features

### Student
- Register a complaint with category, subcategory, and description
- View all your complaints
- Track complaint status and resolution
- Update a complaint (only while Pending)
- Delete a complaint
- Reopen a resolved or rejected complaint
- Give feedback after resolution

### Admin
- View, search, and filter all complaints
- Update complaint status and assigned department
- Add resolution notes (auto-marks as Resolved)
- Delete complaints
- Dashboard summary, category-wise and department-wise counts
- Generate a full text report saved to `data/`

---

## Complaint Categories

| Academic | Non-Academic |
|---|---|
| Attendance, Marks, Exams | Hostel, Mess, Transport |
| Timetable, Faculty | Library, Canteen, Wi-Fi |
| Assignments, Results | Electricity, Water |
| Course Registration | Cleanliness, Security |

---

## Smart Routing

Complaints are automatically assigned to the right department based on subcategory:

| Subcategory | Department |
|---|---|
| Attendance, Marks, Exams, Results, Timetable, Course Registration | Academic Cell |
| Faculty, Assignments | Department Coordinator |
| Hostel, Water, Electricity, Cleanliness | Hostel Administration |
| Mess, Canteen | Mess Committee |
| Wi-Fi | IT Support |
| Library | Library Staff |
| Transport | Transport Department |
| Security | Campus Security |

---

## Complaint Status Flow

```
Pending → In Progress → Resolved → (Feedback)
                      ↘ Rejected → Reopened
```

---

## Admin Login

Default password: `admin123`

Password input is hidden in a real terminal (`System.console`). In some IDEs it may be visible as a fallback.

---

## Notes

- Student IDs are unique — the same ID cannot be registered under two different names
- Data persists in the `data/` folder which is gitignored
- `.class` files are also gitignored
