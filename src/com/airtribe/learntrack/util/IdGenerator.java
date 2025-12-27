package com.airtribe.learntrack.util;

public final class IdGenerator {

    public static int studentIdCounter = 1000;
    public static int courseIdCounter = 100;
    public static int enrollmentCounter = 12000;

    private IdGenerator() {}

    public static int getNextStudentId(){
        return ++studentIdCounter;
    }

    public static int getNextCourseId(){
        return ++courseIdCounter;
    }

    public static int getNextEnrollmentCounter() {
        return ++enrollmentCounter;
    }
}
