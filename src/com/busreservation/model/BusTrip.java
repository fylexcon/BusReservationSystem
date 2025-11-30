package com.busreservation.model;

import java.time.LocalDateTime;

/**
 * Otobüs Seferi sınıfı. Bir sefer, başlangıç şehri, varış şehri, kalkış saati,
 * kapasite ve mevcut yolcu sayısıyla tanımlanır.
 */
public class BusTrip {
    private String tripId;                  // Sefer kimliği (ör. "TR001", "TR002")
    private String startCity;               // Başlangıç şehri
    private String endCity;                 // Varış şehri
    private LocalDateTime departureTime;    // Kalkış tarihi/saati
    private LocalDateTime arrivalTime;      // Varış tarihi/saati
    private int capacity;                   // Toplam koltuk sayısı
    private double price;                   // Bilet fiyatı

    // Constructor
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

    // Getters ve Setters
    public String getTripId() {
        return tripId;
    }

    public String getStartCity() {
        return startCity;
    }

    public String getEndCity() {
        return endCity;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return tripId + " - " + startCity + " → " + endCity +
                " (" + departureTime + ")";
    }

    /**
     * Ağaç karşılaştırması için: tripId'ye göre karşılaştır.
     * BST'de kullanılacak.
     */
    public int compareById(BusTrip other) {
        return this.tripId.compareTo(other.tripId);
    }
}
