package com.busreservation.model;

/**
 * Yolcu sınıfı. Her yolcunun adı, soyadı ve kimlik numarası vardır.
 */
public class Passenger {
    private String id;              // Kimlik numarası (pasaport / TC)
    private String firstName;       // Adı
    private String lastName;        // Soyadı
    private String phoneNumber;     // Telefon numarası

    // Constructor
    public Passenger(String id, String firstName, String lastName, String phoneNumber) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
    }

    // Getters ve Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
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

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String toString() {
        return firstName + " " + lastName + " (" + id + ")";
    }
}
