package com.busreservation.model;

/**
 * Koltuk sınıfı. Her koltuk bir numara ve durum tutar.
 * Durum: AVAILABLE (boş), RESERVED (rezerve), WAITING (beklemeye alınmış).
 */
public class Seat {
    private int seatNumber;                 // Koltuk numarası (1, 2, 3, ...)
    private ReservationStatus status;       // Koltuk durumu
    private Passenger reservedBy;           // Koltuku rezerve eden yolcu (null ise boş)

    // Constructor
    public Seat(int seatNumber) {
        this.seatNumber = seatNumber;
        this.status = ReservationStatus.AVAILABLE;
        this.reservedBy = null;
    }

    // Getters ve Setters
    public int getSeatNumber() {
        return seatNumber;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ReservationStatus status) {
        this.status = status;
    }

    public Passenger getReservedBy() {
        return reservedBy;
    }

    public void setReservedBy(Passenger passenger) {
        this.reservedBy = passenger;
    }

    public boolean isAvailable() {
        return status == ReservationStatus.AVAILABLE;
    }

    @Override
    public String toString() {
        return "Koltuk " + seatNumber + " [" + status.getTurkishName() + "]";
    }
}
