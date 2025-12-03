package com.busreservation.model;

/**
 * Müşteri geçmişi (sık yolcu listesi).
 */
public class CustomerHistory {
    private String customerId;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private int totalReservations;
    private long lastReservationTime;

    public CustomerHistory(String customerId, String firstName, String lastName,
                           String phoneNumber) {
        this.customerId = customerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
        this.totalReservations = 0;
        this.lastReservationTime = System.currentTimeMillis();
    }

    public void incrementReservationCount() {
        this.totalReservations++;
        this.lastReservationTime = System.currentTimeMillis();
    }

    // Getters
    public String getCustomerId() { return customerId; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getPhoneNumber() { return phoneNumber; }
    public int getTotalReservations() { return totalReservations; }
    public long getLastReservationTime() { return lastReservationTime; }

    @Override
    public String toString() {
        return firstName + " " + lastName + " (" + totalReservations + " rezervasyon)";
    }
}
