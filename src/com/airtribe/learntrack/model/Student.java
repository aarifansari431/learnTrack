package com.airtribe.learntrack.model;

public class Student extends Person {

    private String batch;
    private boolean active;

    public Student(int id, String firstName, String lastName) {
        super(id, firstName, lastName);
    }

    public Student(int id, String fname, String lname, String email, String batch, boolean active) {
        super(id, fname, lname, email);
        this.batch = batch;
        this.active = active;
    }

    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public void getDisplayName() {
        System.out.println("Current user Details");
        System.out.println("Student Id: " +id);
        System.out.println("First Name: " +firstName);
        System.out.println("Last Name: " +lastName);
    }
}
