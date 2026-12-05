package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;

/**
 * Handles business logic for managing students in memory.
 */
public class StudentService {

    private final ArrayList<Student> students = new ArrayList<>();

    /**
     * Adds a new student with an email address.
     */
    public Student addStudent(String firstName, String lastName, String email, String batch)
            throws InvalidInputException {
        String validFirst = InputValidator.requireNonEmpty(firstName, "First name");
        String validLast = InputValidator.requireNonEmpty(lastName, "Last name");
        String validEmail = InputValidator.validateOptionalEmail(email);
        String validBatch = InputValidator.requireNonEmpty(batch, "Batch");

        int id = IdGenerator.getNextStudentId();
        Student student;
        if (validEmail.isEmpty()) {
            student = new Student(id, validFirst, validLast, validBatch);
        } else {
            student = new Student(id, validFirst, validLast, validEmail, validBatch);
        }
        students.add(student);
        return student;
    }

    /**
     * Overloaded method to add a student without providing an email address.
     */
    public Student addStudent(String firstName, String lastName, String batch) throws InvalidInputException {
        return addStudent(firstName, lastName, "", batch);
    }

    public ArrayList<Student> listStudents() {
        return new ArrayList<>(students);
    }

    public Student findStudentById(int id) throws EntityNotFoundException {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        throw new EntityNotFoundException("Student with ID " + id + " not found.");
    }

    public Student updateStudent(int id, String firstName, String lastName, String email, String batch)
            throws EntityNotFoundException, InvalidInputException {
        Student student = findStudentById(id);

        if (firstName != null && !firstName.trim().isEmpty()) {
            student.setFirstName(firstName.trim());
        }
        if (lastName != null && !lastName.trim().isEmpty()) {
            student.setLastName(lastName.trim());
        }
        if (email != null && !email.trim().isEmpty()) {
            student.setEmail(InputValidator.validateOptionalEmail(email));
        }
        if (batch != null && !batch.trim().isEmpty()) {
            student.setBatch(batch.trim());
        }

        return student;
    }

    public void deactivateStudent(int id) throws EntityNotFoundException {
        Student student = findStudentById(id);
        student.setActive(false);
    }

    public void removeStudent(int id) throws EntityNotFoundException {
        Student student = findStudentById(id);
        students.remove(student);
    }

    public int getStudentCount() {
        return students.size();
    }
}
