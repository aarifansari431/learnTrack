package com.airtribe.learntrack.constant;

import com.airtribe.learntrack.customExceptions.InvalidInputException;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.services.*;
import com.airtribe.learntrack.util.InputValidator;

import java.util.Scanner;

public class MenuOptions {

    public static void showMainMenu(Scanner sc) {
        while (true) {
            System.out.println("\n==== Main Menu ====");
            System.out.println("1. Student Management");
            System.out.println("2. Course Management");
            System.out.println("3. Enrollment Management");
            System.out.println("4. Exit");

            int choice = InputValidator.readInt(sc, "Choose an option: ");

            switch (choice) {
                case 1 -> showStudentMenu(sc);
                case 2 -> showCourseMenu(sc);
                case 3 -> showEnrollmentMenu(sc);
                case 4 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> throw new InvalidInputException("Invalid menu option");
            }
        }
    }

    private static void showStudentMenu(Scanner sc) {
        StudentService studentService = new StudentServiceImpl();
        while (true) {
            System.out.println("\n---- Student Menu ----");
            System.out.println("1. Add New Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Delete / Deactivate Student");
            System.out.println("5. Back");

            int choice = InputValidator.readInt(sc, "Choose an option: ");

            switch (choice) {
                case 1 -> studentService.addStudent();
                case 2 -> studentService.listStudents();
                case 3 -> {
                    int id = InputValidator.readInt(sc, "Enter Student ID: ");
                    studentService.viewStudent(id);
                }
                case 4 -> {
                    int id = InputValidator.readInt(sc, "Enter Student ID: ");
                    studentService.removeStudent(id);
                }
                case 5 -> { return; }
                default -> throw new InvalidInputException("Invalid menu option");
            }
        }
    }

    private static void showCourseMenu(Scanner sc) {
        CourseService courseService = new CourseServiceImpl();
        while (true) {
            System.out.println("\n---- Course Menu ----");
            System.out.println("1. Add New Course");
            System.out.println("2. View All Courses");
            System.out.println("3. Search Course by ID");
            System.out.println("4. Activate / Deactivate Course");
            System.out.println("5. Back to Main Menu");

            int choice = InputValidator.readInt(sc, "Choose an option: ");

            switch (choice) {
                case 1 -> courseService.addCourse();
                case 2 -> courseService.viewAllCourse();
                case 3 -> {
                    int id = InputValidator.readInt(sc, "Enter Course ID: ");
                    courseService.viewCourseById(id);
                }
                case 4 -> {
                    int id = InputValidator.readInt(sc, "Enter Course ID: ");
                    courseService.viewCourseById(id);
                    System.out.print("Please enter Y to Activate or N to Deactivate Course:");
                    String status = sc.nextLine();
                    courseService.activeOrDeactivateCourse(id, status.equals("Y"));
                }
                case 5 -> { return; }
                default -> throw new InvalidInputException("Invalid menu option");
            }
        }
    }

    private static void showEnrollmentMenu(Scanner sc) {
        EnrollmentService enrollmentService = new EnrollmentService();
        while (true) {
            System.out.println("\n---- Enrollment Menu ----");
            System.out.println("1. Enroll Student in Course");
            System.out.println("2. View all Enrollments");
            System.out.println("3. Update Enrollment Status");
            System.out.println("4. Back to Main Menu");

            int choice = InputValidator.readInt(sc, "Choose an option: ");

            switch (choice) {
                case 1 -> enrollmentService.enrollStudent();
                case 2 -> enrollmentService.viewAllEnrollment();
                case 3 -> {
                    int id = InputValidator.readInt(sc, "Enter Enrollment id: ");
                    EnrollmentStatus status = InputValidator.readEnrollmentStatus(sc);
                    enrollmentService.markEnrollmentStatus(id, status);
                }
                case 4 -> { return; }
                default -> throw new InvalidInputException("Invalid menu option");
            }
        }
    }
}
