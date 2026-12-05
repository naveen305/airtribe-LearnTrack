package com.airtribe.learntrack.entity;

/**
 * Base class representing a person in the LearnTrack system.
 * Demonstrates encapsulation and serves as the superclass for Student and Trainer.
 */
public class Person {

    private int id;
    private String firstName;
    private String lastName;
    private String email;

    public Person() {
    }

    public Person(int id, String firstName, String lastName, String email) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Returns a formatted display name. Subclasses override this method
     * to provide specialized display formats (polymorphism).
     */
    public String getDisplayName() {
        return firstName + " " + lastName;
    }
}
