package com.busreservation.service;

import com.busreservation.model.Seat;
import com.busreservation.model.ReservationStatus;
import com.busreservation.datastructure.linkedlist.LinkedSeatList;
import java.util.List;

/**
 * Koltuk yönetim servisi.
 * Bir sefer için tüm koltukları bağlı listede tutarak yönetir.
 *
 * Veri Yapısı: Linked List (bağlı liste)
 * - Ekleme: O(n)
 * - Arama: O(n)
 * - Güncelleme: O(n)
 * - Duruma göre getir: O(n)
 */
public class SeatService {
    private LinkedSeatList seatList;

    // Constructor
    public SeatService(int totalSeats) {
        this.seatList = new LinkedSeatList();

        // Tüm koltukları başlangıçta AVAILABLE olarak ekle
        for (int i = 1; i <= totalSeats; i++) {
            Seat seat = new Seat(i);
            seatList.addSeat(seat);
        }
    }

    /**
     * Koltuk numarasına göre koltuk getir.
     */
    public Seat getSeat(int seatNumber) {
        return seatList.getSeat(seatNumber);
    }

    /**
     * Koltuk numarasına göre koltuk durumunu güncelle.
     */
    public boolean updateSeatStatus(int seatNumber, ReservationStatus status,
                                    com.busreservation.model.Passenger passenger) {
        Seat seat = seatList.getSeat(seatNumber);
        if (seat != null) {
            seat.setStatus(status);
            seat.setReservedBy(passenger);
            return true;
        }
        return false;
    }

    /**
     * Belirli duruma sahip koltukları getir.
     */
    public List<Seat> getSeatsByStatus(ReservationStatus status) {
        return seatList.getSeatsByStatus(status);
    }

    /**
     * Tüm koltukları getir.
     */
    public List<Seat> getAllSeats() {
        return seatList.getAllSeats();
    }

    /**
     * Boş koltuk sayısı.
     */
    public int getAvailableSeatsCount() {
        return seatList.getAvailableSeatsCount();
    }

    /**
     * Toplam koltuk sayısı.
     */
    public int getTotalSeatsCount() {
        return seatList.getSize();
    }

    /**
     * Belirli bir koltuk rezerve edilebilir mi?
     */
    public boolean canReserveSeat(int seatNumber) {
        Seat seat = seatList.getSeat(seatNumber);
        return seat != null && seat.isAvailable();
    }
}
