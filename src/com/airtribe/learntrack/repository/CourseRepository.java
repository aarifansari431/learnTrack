package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.customExceptions.EntityNotFoundException;
import com.airtribe.learntrack.model.Course;

import java.util.HashMap;
import java.util.List;

public class CourseRepository {

    private final HashMap<Integer, Course> courseMap = new HashMap<>();

    public void save(Course course) {
        courseMap.put(course.getId(), course);
    }

    public Course getById(int id) {
        Course course = courseMap.get(id);
        if (course == null) {
            throw new EntityNotFoundException("Course not found for id: " + id);
        }
        return course;
    }

    public List<Course> getAll() {
        return courseMap.values().stream().toList();
    }

    public void setActive(int id, boolean active) {
        Course course = getById(id);
        course.setActive(active);
    }
}
