package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Complaint {

    public static final String STATUS_PENDING     = "Pending";
    public static final String STATUS_IN_PROGRESS = "In Progress";
    public static final String STATUS_RESOLVED    = "Resolved";
    public static final String STATUS_REJECTED    = "Rejected";
    public static final String STATUS_REOPENED    = "Reopened";

    private String complaintId;
    private String studentId;
    private String studentName;
    private String mainCategory;
    private String subCategory;
    private String description;
    private String status;
    private String assignedDepartment;
    private String dateCreated;
    private String resolutionNote;
    private String feedback;

    public Complaint(String complaintId, String studentId, String studentName,
                     String mainCategory, String subCategory,
                     String description, String assignedDepartment) {
        this.complaintId        = complaintId;
        this.studentId          = studentId;
        this.studentName        = studentName;
        this.mainCategory       = mainCategory;
        this.subCategory        = subCategory;
        this.description        = description;
        this.status             = STATUS_PENDING;
        this.assignedDepartment = assignedDepartment;
        this.dateCreated        = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        this.resolutionNote     = "";
        this.feedback           = "";
    }

    public String getComplaintId()        { return complaintId; }
    public String getStudentId()          { return studentId; }
    public String getStudentName()        { return studentName; }
    public String getMainCategory()       { return mainCategory; }
    public String getSubCategory()        { return subCategory; }
    public String getDescription()        { return description; }
    public String getStatus()             { return status; }
    public String getAssignedDepartment() { return assignedDepartment; }
    public String getDateCreated()        { return dateCreated; }
    public String getResolutionNote()     { return resolutionNote; }
    public String getFeedback()           { return feedback; }

    public void setDescription(String d)        { this.description = d; }
    public void setStatus(String s)             { this.status = s; }
    public void setAssignedDepartment(String d) { this.assignedDepartment = d; }
    public void setResolutionNote(String n)     { this.resolutionNote = n; }
    public void setFeedback(String f)           { this.feedback = f; }

    public String toFileLine() {
        return complaintId + "|" + studentId + "|" + studentName + "|"
                + mainCategory + "|" + subCategory + "|"
                + description.replace("|", "~") + "|"
                + status + "|" + assignedDepartment + "|" + dateCreated + "|"
                + resolutionNote.replace("|", "~") + "|"
                + feedback.replace("|", "~");
    }

    public static Complaint fromFileLine(String line) {
        String[] p = line.split("\\|", -1);
        Complaint c = new Complaint(p[0], p[1], p[2], p[3], p[4],
                p[5].replace("~", "|"), p[7]);
        c.status         = p[6];
        c.dateCreated    = p[8];
        c.resolutionNote = p[9].replace("~", "|");
        c.feedback       = p[10].replace("~", "|");
        return c;
    }

    @Override
    public String toString() {
        return "\n  ID          : " + complaintId
             + "\n  Student     : " + studentName + " (" + studentId + ")"
             + "\n  Category    : " + mainCategory + " > " + subCategory
             + "\n  Description : " + description
             + "\n  Status      : " + status
             + "\n  Department  : " + assignedDepartment
             + "\n  Date        : " + dateCreated
             + "\n  Resolution  : " + (resolutionNote.isEmpty() ? "N/A" : resolutionNote)
             + "\n  Feedback    : " + (feedback.isEmpty() ? "N/A" : feedback)
             + "\n  " + "-".repeat(50);
    }
}
