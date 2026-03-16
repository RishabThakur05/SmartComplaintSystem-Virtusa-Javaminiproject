package service;

import model.Complaint;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ComplaintService {

    private final List<Complaint> complaints;

    public ComplaintService() {
        this.complaints = FileHandler.loadAll();
    }

    public Complaint register(String studentId, String studentName,
                              String mainCategory, String subCategory,
                              String description) {
        String id   = "CMP-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        String dept = DepartmentRouter.route(subCategory);
        Complaint c = new Complaint(id, studentId, studentName,
                mainCategory, subCategory, description, dept);
        complaints.add(c);
        save();
        return c;
    }

    public List<Complaint> getAll() {
        return new ArrayList<>(complaints);
    }

    public List<Complaint> getByStudent(String studentId) {
        List<Complaint> result = new ArrayList<>();
        for (Complaint c : complaints)
            if (c.getStudentId().equalsIgnoreCase(studentId))
                result.add(c);
        return result;
    }

    public Complaint findById(String id) {
        for (Complaint c : complaints)
            if (c.getComplaintId().equalsIgnoreCase(id))
                return c;
        return null;
    }

    public List<Complaint> searchByName(String name) {
        List<Complaint> result = new ArrayList<>();
        for (Complaint c : complaints)
            if (c.getStudentName().toLowerCase().contains(name.toLowerCase()))
                result.add(c);
        return result;
    }

    public List<Complaint> filterByCategory(String category) {
        List<Complaint> result = new ArrayList<>();
        for (Complaint c : complaints)
            if (c.getMainCategory().equalsIgnoreCase(category))
                result.add(c);
        return result;
    }

    public List<Complaint> filterBySubCategory(String sub) {
        List<Complaint> result = new ArrayList<>();
        for (Complaint c : complaints)
            if (c.getSubCategory().equalsIgnoreCase(sub))
                result.add(c);
        return result;
    }

    public List<Complaint> filterByStatus(String status) {
        List<Complaint> result = new ArrayList<>();
        for (Complaint c : complaints)
            if (c.getStatus().equalsIgnoreCase(status))
                result.add(c);
        return result;
    }

    public boolean updateDescription(String id, String desc) {
        Complaint c = findById(id);
        if (c == null || !c.getStatus().equals(Complaint.STATUS_PENDING)) return false;
        c.setDescription(desc);
        save();
        return true;
    }

    public boolean updateStatus(String id, String status) {
        Complaint c = findById(id);
        if (c == null) return false;
        c.setStatus(status);
        save();
        return true;
    }

    public boolean assignDepartment(String id, String dept) {
        Complaint c = findById(id);
        if (c == null) return false;
        c.setAssignedDepartment(dept);
        save();
        return true;
    }

    public boolean resolve(String id, String note) {
        Complaint c = findById(id);
        if (c == null) return false;
        c.setResolutionNote(note);
        c.setStatus(Complaint.STATUS_RESOLVED);
        save();
        return true;
    }

    public boolean addFeedback(String id, String feedback) {
        Complaint c = findById(id);
        if (c == null || !c.getStatus().equals(Complaint.STATUS_RESOLVED)) return false;
        c.setFeedback(feedback);
        save();
        return true;
    }

    public boolean reopen(String id) {
        Complaint c = findById(id);
        if (c == null) return false;
        if (!c.getStatus().equals(Complaint.STATUS_RESOLVED)
                && !c.getStatus().equals(Complaint.STATUS_REJECTED)) return false;
        c.setStatus(Complaint.STATUS_REOPENED);
        save();
        return true;
    }

    public boolean delete(String id) {
        Complaint c = findById(id);
        if (c == null) return false;
        complaints.remove(c);
        save();
        return true;
    }

    public long countByStatus(String status) {
        long count = 0;
        for (Complaint c : complaints)
            if (c.getStatus().equalsIgnoreCase(status)) count++;
        return count;
    }

    public long countByCategory(String cat) {
        long count = 0;
        for (Complaint c : complaints)
            if (c.getMainCategory().equalsIgnoreCase(cat)) count++;
        return count;
    }

    public long countBySubCategory(String sub) {
        long count = 0;
        for (Complaint c : complaints)
            if (c.getSubCategory().equalsIgnoreCase(sub)) count++;
        return count;
    }

    public long countByDepartment(String dept) {
        long count = 0;
        for (Complaint c : complaints)
            if (c.getAssignedDepartment().equalsIgnoreCase(dept)) count++;
        return count;
    }

    private void save() {
        FileHandler.saveAll(complaints);
    }
}
