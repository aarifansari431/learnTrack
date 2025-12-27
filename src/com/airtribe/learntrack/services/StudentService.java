package com.airtribe.learntrack.services;

import com.airtribe.learntrack.model.Student;

import java.util.List;

public interface StudentService {

    public Student getStudentInputs();
    public void addStudent();
    public void listStudents();
    public void viewStudent(int id);
    public void removeStudent(int id);
}
