package com.airtribe.learntrack.services;

import com.airtribe.learntrack.model.Student;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.List;
import java.util.Scanner;

public class StudentServiceImpl implements StudentService {
    Scanner sc = new Scanner(System.in);
    private final StudentRepository repository = new StudentRepository();

    @Override
    public Student getStudentInputs() {
        System.out.print("Enter Student First Name: ");
        String fname = sc.nextLine().trim();
        System.out.print("Enter Student Last Name: ");
        String lname = sc.nextLine().trim();
        System.out.print("Enter Student Email: ");
        String email = sc.nextLine().trim();
        System.out.print("Enter Student Batch: ");
        String batch = sc.nextLine().trim();
        return new Student(IdGenerator.getNextStudentId(), fname, lname, email, batch, true);
    }

    @Override
    public void addStudent() {
        Student student  = this.getStudentInputs();
        repository.save(student);
    }

    @Override
    public void listStudents() {
        List<Student> studentList = repository.getAll();
        displayStudent(studentList);
    }

    @Override
    public void viewStudent(int id) {
        Student student = repository.getById(id);
        displayStudent(student);
    }

    @Override
    public void removeStudent(int id) {
        repository.deactivate(id);
    }

    //used two methods just to show method overriding
    private void displayStudent(List<Student> studentList) {
        System.out.printf(
                "%-10s %-15s %-15s %-25s %-10s %-10s%n",
                "ID", "First Name", "Last Name", "Email", "Batch", "Active"
        );
        System.out.println("------------------------------------------------------------------------------------------");
        for (Student student : studentList) {
            System.out.printf(
                    "%-10d %-15s %-15s %-25s %-10s %-10s%n",
                    student.getId(),
                    student.getFirstName(),
                    student.getLastName(),
                    student.getEmail(),
                    student.getBatch(),
                    student.isActive() ? "Yes" : "No"
            );
        }
    }

    private void displayStudent(Student student) {
        System.out.printf(
                "%-10s %-15s %-15s %-25s %-10s %-10s%n",
                "ID", "First Name", "Last Name", "Email", "Batch", "Active"
        );
        System.out.println("------------------------------------------------------------------------------------------");
            System.out.printf(
                    "%-10d %-15s %-15s %-25s %-10s %-10s%n",
                    student.getId(),
                    student.getFirstName(),
                    student.getLastName(),
                    student.getEmail(),
                    student.getBatch(),
                    student.isActive() ? "Yes" : "No"
            );
    }
}
