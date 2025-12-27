package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.customExceptions.EntityNotFoundException;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.model.Enrollment;

import java.util.HashMap;
import java.util.List;

public class EnrollmentRepository {

    private final HashMap<Integer, Enrollment> enrollmentMap = new HashMap<>();

    public void save(Enrollment enrollment) {
        enrollmentMap.put(enrollment.getId(), enrollment);
    }

    public Enrollment getById(int id) {
        Enrollment enrollment = enrollmentMap.get(id);
        if (enrollment == null) {
            throw new EntityNotFoundException("Enrollment not found with Id: " + id);
        }
        return enrollment;
    }

    public List<Enrollment> getAll() {
        return enrollmentMap.values().stream().toList();
    }

    public void updateStatus(int id, EnrollmentStatus status) {
        Enrollment enrollment = getById(id);
        enrollment.setStatus(status);
    }
}
