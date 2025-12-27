package com.airtribe.learntrack.util;

import com.airtribe.learntrack.customExceptions.InvalidInputException;
import com.airtribe.learntrack.enums.EnrollmentStatus;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class InputValidator {

    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static int readInt(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                throw new InvalidInputException("Please enter a valid number.");
            }
        }
    }

    public static LocalDate readEnrollmentDate(Scanner sc) {
        LocalDate enrollmentDate = null;

        while (enrollmentDate == null) {
            System.out.print("Enter Enrollment Date (yyyy-MM-dd): ");
            String dateStr = sc.nextLine().trim();

            try {
                enrollmentDate = LocalDate.parse(dateStr, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please try again.");
            }
        }
        return enrollmentDate;
    }

    public static EnrollmentStatus readEnrollmentStatus(Scanner sc) {
        EnrollmentStatus status = null;

        while (status == null) {
            System.out.print("Enter Status (ACTIVE, COMPLETED, CANCELLED): ");
            String statusStr = sc.nextLine().trim().toUpperCase();

            try {
                status = EnrollmentStatus.valueOf(statusStr);
            } catch (IllegalArgumentException e) {
                System.out.println(
                        "Invalid status. Please enter ACTIVE, COMPLETED, or CANCELLED."
                );
            }
        }
        return status;
    }
}
