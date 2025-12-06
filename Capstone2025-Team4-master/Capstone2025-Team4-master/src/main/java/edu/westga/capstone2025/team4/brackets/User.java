package edu.westga.capstone2025.team4.brackets;


/**
 * Represents a user in the system.
 * A user has attributes such as first name, last name, age, and title.
 */
public class User {
    private String firstName;
    private String lastName;
    private int age;

    /**
     * Constructs a new User with the specified details.
     *
     * @param firstName the first name of the user
     * @param lastName the last name of the user
     * @param age the age of the user
     */
    public User(String firstName, String lastName, int age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }

    /**
     * Gets the full name of the user.

     *
     * @return the full name
     */
    public String getFullName() {
        return firstName + " " + lastName;
    }

    /**
     * Gets the age of the user.
     *
     * @return the age
     */
    public int getAge() {
        return age;
    }

    /**
     * Sets the first name of the user.
     *
     * @param firstName the new first name
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     * Sets the last name of the user.
     *
     * @param lastName the new last name
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    /**
     * Sets the age of the user.
     *
     * @param age the new age
     */
    public void setAge(int age) {
        this.age = age;
    }

}

