package com.busreservation.model;

import java.time.LocalDateTime;

/**
 * Otobüs Seferi sınıfı (geliştirilmiş).
 */
public class BusTrip implements Comparable<BusTrip> {
    private String tripId;
    private String startCity;
    private String endCity;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private int capacity;
    private double price;

    public BusTrip(String tripId, String startCity, String endCity,
                   LocalDateTime departureTime, LocalDateTime arrivalTime,
                   int capacity, double price) {
        this.tripId = tripId;
        this.startCity = startCity;
        this.endCity = endCity;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.capacity = capacity;
        this.price = price;
    }

    // Getters
    public String getTripId() { return tripId; }
    public String getStartCity() { return startCity; }
    public String getEndCity() { return endCity; }
    public LocalDateTime getDepartureTime() { return departureTime; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public int getCapacity() { return capacity; }
    public double getPrice() { return price; }

    public int compareById(BusTrip other) {
        return this.tripId.compareTo(other.tripId);
    }

    @Override
    public int compareTo(BusTrip other) {
        return this.departureTime.compareTo(other.departureTime);
    }

    @Override
    public String toString() {
        return tripId + " - " + startCity + " → " + endCity + " | " + departureTime + " | ₺" + price;
    }
}
