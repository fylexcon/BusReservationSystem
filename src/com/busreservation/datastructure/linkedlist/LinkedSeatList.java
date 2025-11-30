package com.busreservation.datastructure.linkedlist;

import com.busreservation.model.Seat;
import com.busreservation.model.ReservationStatus;
import java.util.ArrayList;
import java.util.List;

/**
 * Bağlı Liste tabanlı Koltuk Listesi.
 * Bir sefer için tüm koltukları (1'den capacity'ye kadar) sırayla tutar.
 *
 * İşlemler:
 * - addSeat(Seat): Koltuk ekle - O(n)
 * - getSeat(int): Koltuk numarasına göre getir - O(n)
 * - getSeatByStatus(ReservationStatus): Durumuna göre koltukları getir - O(n)
 * - updateSeat(int, Seat): Koltuku güncelle - O(n)
 * - getAllSeats(): Tüm koltukları döndür - O(n)
 */
public class LinkedSeatList {
    private LinkedListNode head;    // Listenin başı
    private int size;               // Listenin boyutu

    // Constructor
    public LinkedSeatList() {
        this.head = null;
        this.size = 0;
    }

    /**
     * Yeni bir koltuk ekle.
     * Listenin sonuna eklenir - O(n).
     */
    public void addSeat(Seat seat) {
        LinkedListNode newNode = new LinkedListNode(seat);

        if (head == null) {
            head = newNode;
        } else {
            LinkedListNode current = head;
            while (current.getNext() != null) {
                current = current.getNext();
            }
            current.setNext(newNode);
        }

        size++;
    }

    /**
     * Koltuk numarasına göre koltuk getir.
     * O(n) - en kötü durumda tüm listeyi gezmek gerekebilir.
     */
    public Seat getSeat(int seatNumber) {
        LinkedListNode current = head;

        while (current != null) {
            if (current.getSeat().getSeatNumber() == seatNumber) {
                return current.getSeat();
            }
            current = current.getNext();
        }

        return null; // Koltuk bulunamadı
    }

    /**
     * Belirli bir duruma sahip tüm koltukları getir.
     * Örneğin: AVAILABLE olanları getir.
     */
    public List<Seat> getSeatsByStatus(ReservationStatus status) {
        List<Seat> result = new ArrayList<>();
        LinkedListNode current = head;

        while (current != null) {
            if (current.getSeat().getStatus() == status) {
                result.add(current.getSeat());
            }
            current = current.getNext();
        }

        return result;
    }

    /**
     * Bir koltuku güncelle.
     * Örneğin: Koltuk durumunu değiştir.
     */
    public boolean updateSeat(int seatNumber, Seat updatedSeat) {
        LinkedListNode current = head;

        while (current != null) {
            if (current.getSeat().getSeatNumber() == seatNumber) {
                current.setSeat(updatedSeat);
                return true;
            }
            current = current.getNext();
        }

        return false; // Güncellemeye kılkı olmadı
    }

    /**
     * Tüm koltukları döndür.
     */
    public List<Seat> getAllSeats() {
        List<Seat> result = new ArrayList<>();
        LinkedListNode current = head;

        while (current != null) {
            result.add(current.getSeat());
            current = current.getNext();
        }

        return result;
    }

    /**
     * Listenin boyutu.
     */
    public int getSize() {
        return size;
    }

    /**
     * Liste boş mu?
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Boş koltuk sayısı.
     */
    public int getAvailableSeatsCount() {
        return getSeatsByStatus(ReservationStatus.AVAILABLE).size();
    }
}
