package com.airtribe.learntrack.util;

/**
 * Utility class for generating sequential unique IDs across entities.
 * Demonstrates static fields and static methods.
 */
public class IdGenerator {

    private static int studentIdCounter = 1000;
    private static int courseIdCounter = 2000;
    private static int enrollmentIdCounter = 3000;
    private static int trainerIdCounter = 4000;

    private IdGenerator() {
        // Utility class; prevent instantiation
    }

    public static int getNextStudentId() {
        studentIdCounter++;
        return studentIdCounter;
    }

    public static int getNextCourseId() {
        courseIdCounter++;
        return courseIdCounter;
    }

    public static int getNextEnrollmentId() {
        enrollmentIdCounter++;
        return enrollmentIdCounter;
    }

    public static int getNextTrainerId() {
        trainerIdCounter++;
        return trainerIdCounter;
    }
}
