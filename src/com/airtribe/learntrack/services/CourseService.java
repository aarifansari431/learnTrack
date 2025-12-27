package com.airtribe.learntrack.services;

import com.airtribe.learntrack.model.Course;

import java.util.List;

public interface CourseService {
    public Course getCourseInputs();
    public void addCourse();
    public void viewAllCourse();
    public void viewCourseById(int id);
    public void activeOrDeactivateCourse(int courseId, boolean activate);
}
