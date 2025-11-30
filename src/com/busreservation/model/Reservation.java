package com.busreservation.model;

import java.time.LocalDateTime;

/**
 * Rezervasyon sınıfı. Bir yolcunun, belirli bir sefer ve koltuk için yaptığı rezervasyonu tutar.
 */
public class Reservation {
    private String reservationId;           // Rezervasyon kimliği (otomatik oluşturulur)
    private Passenger passenger;            // Yolcu bilgisi
    private BusTrip trip;                   // Sefer
    private Seat seat;                      // Koltuk
    private LocalDateTime reservationTime;  // Rezervasyon tarihi/saati
    private ReservationStatus status;       // Durum

    // Constructor
    public Reservation(String reservationId, Passenger passenger, BusTrip trip,
                       Seat seat, LocalDateTime reservationTime, ReservationStatus status) {
        this.reservationId = reservationId;
        this.passenger = passenger;
        this.trip = trip;
        this.seat = seat;
        this.reservationTime = reservationTime;
        this.status = status;
    }

    // Getters ve Setters
    public String getReservationId() {
        return reservationId;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public BusTrip getTrip() {
        return trip;
    }

    public Seat getSeat() {
        return seat;
    }

    public LocalDateTime getReservationTime() {
        return reservationTime;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ReservationStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Rezervasyon #" + reservationId + " - " + passenger +
                " - Sefer: " + trip.getTripId() + " - " + seat;
    }
}
