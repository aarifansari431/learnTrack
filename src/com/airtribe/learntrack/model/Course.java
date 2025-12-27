package com.airtribe.learntrack.model;

public class Course {
    private int id;
    private String courseName;
    private String description;
    private int durationInWeek;
    private boolean active;

    public Course(int id, String courseName, String description, int durationInWeek, boolean active) {
        this.id = id;
        this.courseName = courseName;
        this.description = description;
        this.durationInWeek = durationInWeek;
        this.active = active;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getDurationInWeek() {
        return durationInWeek;
    }

    public void setDurationInWeek(int durationInWeek) {
        this.durationInWeek = durationInWeek;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

}
