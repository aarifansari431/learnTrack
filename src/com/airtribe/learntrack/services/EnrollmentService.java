package com.airtribe.learntrack.services;

import com.airtribe.learntrack.customExceptions.EntityNotFoundException;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.model.Enrollment;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Scanner;

public class EnrollmentService {

    Scanner sc = new Scanner(System.in);
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private final EnrollmentRepository repository = new EnrollmentRepository();

    private Enrollment getEnrollmentsInput() {
        System.out.print("Enter Student ID: ");
        int studentId = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Course ID: ");
        int courseId = sc.nextInt();
        sc.nextLine();
        LocalDate enrollmentDate = InputValidator.readEnrollmentDate(sc);
        EnrollmentStatus status = InputValidator.readEnrollmentStatus(sc);
        return new Enrollment(IdGenerator.getNextEnrollmentCounter(), studentId, courseId, enrollmentDate, status);
    }

    public void enrollStudent() {
        Enrollment enrollment = getEnrollmentsInput();
        repository.save(enrollment);
    }

    public void viewAllEnrollment() {
        System.out.printf("%-5s %-10s %-10s %-15s %-10s%n", "ID", "Student ID", "Course ID", "Enrollment Date", "Status");
        System.out.println("------------------------------------------------------------");
        for (Enrollment enrollment:repository.getAll()) {
            System.out.printf(
                    "%-5d %-10d %-10d %-15s %-10s%n",
                    enrollment.getId(),
                    enrollment.getStudentId(),
                    enrollment.getCourseId(),
                    enrollment.getEnrollmentDate().format(DATE_FORMAT),
                    enrollment.getStatus()
            );
        }
    }

    public void markEnrollmentStatus(int id, EnrollmentStatus status) {
        repository.updateStatus(id, status);
    }
}
