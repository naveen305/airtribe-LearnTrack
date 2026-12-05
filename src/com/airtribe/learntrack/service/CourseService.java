package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;

/**
 * Handles business logic for managing courses in memory.
 */
public class CourseService {

    private final ArrayList<Course> courses = new ArrayList<>();

    public Course addCourse(String courseName, String description, int durationInWeeks)
            throws InvalidInputException {
        String validName = InputValidator.requireNonEmpty(courseName, "Course name");
        String validDesc = InputValidator.requireNonEmpty(description, "Description");
        int validDuration = InputValidator.requirePositiveInt(durationInWeeks, "Duration (weeks)");

        int id = IdGenerator.getNextCourseId();
        Course course = new Course(id, validName, validDesc, validDuration);
        courses.add(course);
        return course;
    }

    public ArrayList<Course> listCourses() {
        return new ArrayList<>(courses);
    }

    public Course findCourseById(int id) throws EntityNotFoundException {
        for (Course course : courses) {
            if (course.getId() == id) {
                return course;
            }
        }
        throw new EntityNotFoundException("Course with ID " + id + " not found.");
    }

    public void setCourseActiveStatus(int id, boolean active) throws EntityNotFoundException {
        Course course = findCourseById(id);
        course.setActive(active);
    }

    public int getCourseCount() {
        return courses.size();
    }
}
