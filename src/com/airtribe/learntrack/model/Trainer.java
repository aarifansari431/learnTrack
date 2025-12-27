package com.airtribe.learntrack.model;

public class Trainer extends Person{
    private String specializedIn;
    private String yearOfExperience;

    public String getSpecializedIn() {
        return specializedIn;
    }

    public void setSpecializedIn(String specializedIn) {
        this.specializedIn = specializedIn;
    }

    public String getYearOfExperience() {
        return yearOfExperience;
    }

    public void setYearOfExperience(String yearOfExperience) {
        this.yearOfExperience = yearOfExperience;
    }

    @Override
    public void getDisplayName() {
        System.out.println("Trainer Details");
        System.out.println("Student Id: " +id);
        System.out.println("First Name: " +firstName);
        System.out.println("Last Name: " +lastName);
        System.out.println("Specialized in :" +getSpecializedIn());
        System.out.println("Year of Experience: " +getYearOfExperience());
    }
}
