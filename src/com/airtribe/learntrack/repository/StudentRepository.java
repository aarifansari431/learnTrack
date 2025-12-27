package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.customExceptions.EntityNotFoundException;
import com.airtribe.learntrack.model.Student;

import java.util.HashMap;
import java.util.List;

public class StudentRepository {

    private final HashMap<Integer, Student> studentMap = new HashMap<>();

    public void save(Student student) {
        studentMap.put(student.getId(), student);
    }

    public Student getById(int id) {
        Student student = studentMap.get(id);
        if (student == null) {
            throw new EntityNotFoundException("Student not present with Id: " + id);
        }
        return student;
    }

    public List<Student> getAll() {
        return studentMap.values().stream().toList();
    }

    public void deactivate(int id) {
        Student student = getById(id);
        student.setActive(false);
    }

}
