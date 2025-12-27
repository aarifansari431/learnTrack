package com.airtribe.learntrack.services;

import com.airtribe.learntrack.model.Course;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CourseServiceImpl implements CourseService{
    private Scanner sc = new Scanner(System.in);
    private final CourseRepository repository = new CourseRepository();

    @Override
    public Course getCourseInputs() {
        System.out.print("Enter Course Name: ");
        String cname = sc.nextLine().trim();
        System.out.print("Enter Course Description: ");
        String description = sc.nextLine().trim();
        System.out.print("Enter Duration (in weeks): ");
        int durationWeeks = sc.nextInt();
        sc.nextLine();
        return new Course(IdGenerator.getNextCourseId(), cname, description, durationWeeks, false);
    }

    @Override
    public void addCourse() {
        Course course = this.getCourseInputs();
        repository.save(course);
    }

    @Override
    public void viewCourseById(int id) {
        Course course = repository.getById(id);
        displayCourses(new ArrayList<>(List.of(course)));
    }

    @Override
    public void viewAllCourse() {
        List<Course> courseList = repository.getAll();
        displayCourses(courseList);
    }

    @Override
    public void activeOrDeactivateCourse(int courseId, boolean activate) {
        repository.setActive(courseId, activate);
        if(activate) {
            System.out.println("Course has been activated");
        } else {
            System.out.println("Course has been deactivated");
        }
    }

    private void displayCourses(List<Course> courseList) {
        System.out.printf(
                "%-10s %-20s %-30s %-10s %-10s%n",
                "ID", "Course Name", "Description", "Duration", "Active"
        );
        System.out.println("------------------------------------------------------------------------------------------");
        for (Course course : courseList) {
            System.out.printf(
                    "%-10d %-20s %-30s %-10d %-10s%n",
                    course.getId(),
                    course.getCourseName(),
                    course.getDescription(),
                    course.getDurationInWeek(),
                    course.isActive() ? "Yes" : "No"
            );
        }
    }
}
