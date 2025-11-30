package com.busreservation.service;

import com.busreservation.model.*;
import com.busreservation.datastructure.queue.WaitingQueue;
import com.busreservation.datastructure.stack.OperationStack;
import com.busreservation.utils.FileManager;
import java.time.LocalDateTime;
import java.util.*;

/**
 * Rezervasyon yönetim servisi.
 * Rezervasyonları tutar, iptal eder, bekleme listesini yönetir.
 * Veri kalıcılığı: FileManager ile dosyaya kaydeder.
 * İşlem geçmişi: OperationStack ile geri alma mantığını hazırlar.
 *
 * Veri Yapıları:
 * - Aktif Rezervasyonlar: HashMap (hızlı arama)
 * - Bekleme Listesi: Queue (FIFO - ilk gelen ilk çıkar)
 * - İşlem Geçmişi: Stack (LIFO - undo mantığı için)
 */
public class ReservationService {
    private Map<String, Reservation> activeReservations;  // Aktif rezervasyonlar
    private WaitingQueue waitingQueue;                     // Bekleme kuyruğu
    private OperationStack operationHistory;               // İşlem geçmişi (undo için)
    private SeatService seatService;
    private FileManager fileManager;
    private int reservationCounter;

    // Constructor
    public ReservationService(SeatService seatService) {
        this.activeReservations = new HashMap<>();
        this.waitingQueue = new WaitingQueue();
        this.operationHistory = new OperationStack();
        this.seatService = seatService;
        this.fileManager = new FileManager();
        this.reservationCounter = 1000;

        // Eski verileri yükle
        loadReservationsFromFile();
    }

    /**
     * Dosyadan eski rezervasyonları yükle.
     * (Basit yükleme - tam bir sefer ve koltuk eşleşmesi gerekir)
     */
    private void loadReservationsFromFile() {
        List<String> lines = fileManager.loadReservationLines();
        // Not: Gerçek implementasyonda seferler de yüklenmeli
        // Şimdilik log olarak tutuyoruz
        if (!lines.isEmpty()) {
            System.out.println("[SISTEM] " + lines.size() + " eski rezervasyon bulundu.");
        }
    }

    /**
     * Yeni bir rezervasyon yap.
     * Ayrıca işlemi yığına ekle (undo için).
     */
    public Reservation makeReservation(Passenger passenger, BusTrip trip, int seatNumber) {
        String reservationId = "RES" + (++reservationCounter);
        LocalDateTime now = LocalDateTime.now();

        if (seatService == null) {
            System.err.println("[HATA] SeatService null!");
            return null;
        }

        Seat seat = seatService.getSeat(seatNumber);

        if (seat == null) {
            return null; // Koltuk bulunamadı
        }

        // Eğer koltuk boşsa, direkt rezerve et
        if (seat.isAvailable()) {
            seatService.updateSeatStatus(seatNumber, ReservationStatus.RESERVED, passenger);
            Reservation reservation = new Reservation(
                    reservationId, passenger, trip, seat, now, ReservationStatus.RESERVED
            );
            activeReservations.put(reservationId, reservation);

            // İşlemi yığına ekle (UNDO için)
            operationHistory.push(reservation, "RESERVE");

            // Dosyaya kaydet
            saveReservations();

            System.out.println("[SISTEM] Rezervasyon yapıldı: " + reservationId);
            return reservation;
        } else {
            // Koltuk dolu ise, bekleme listesine ekle
            waitingQueue.enqueue(passenger);
            Reservation reservation = new Reservation(
                    reservationId, passenger, trip, seat, now, ReservationStatus.WAITING
            );

            System.out.println("[SISTEM] " + passenger + " bekleme listesine eklendi.");
            return reservation;
        }
    }

    /**
     * Rezervasyonu iptal et.
     * Bekleme listesinin başındakine koltuk ver.
     */
    public boolean cancelReservation(String reservationId) {
        Reservation reservation = activeReservations.remove(reservationId);

        if (reservation == null) {
            return false; // Rezervasyon bulunamadı
        }

        // İşlemi yığına ekle (UNDO için)
        operationHistory.push(reservation, "CANCEL");

        // Koltuk durumunu AVAILABLE yap
        int seatNumber = reservation.getSeat().getSeatNumber();
        seatService.updateSeatStatus(seatNumber, ReservationStatus.AVAILABLE, null);

        // Bekleme listesinin başındaki kişiye koltuk ver
        if (!waitingQueue.isEmpty()) {
            Passenger nextPassenger = waitingQueue.dequeue();
            seatService.updateSeatStatus(seatNumber, ReservationStatus.RESERVED, nextPassenger);
            System.out.println("[SISTEM] " + nextPassenger + " bekleme listesinden çıkıp koltuk " + seatNumber + " atanmıştır.");
        }

        // Dosyaya kaydet
        saveReservations();

        System.out.println("[SISTEM] Rezervasyon iptal edildi: " + reservationId);
        return true;
    }

    /**
     * Son işlemi geri al (Undo).
     */
    public boolean undoLastOperation() {
        OperationStack.OperationNode operation = operationHistory.pop();

        if (operation == null) {
            System.out.println("[SISTEM] Geri almak için işlem yok.");
            return false;
        }

        if (operation.getOperationType().equals("RESERVE")) {
            // RESERVE işlemini geri al = İptal yap
            cancelReservation(operation.reservation.getReservationId());
        } else if (operation.getOperationType().equals("CANCEL")) {
            // CANCEL işlemini geri al = Yeniden rezerve et
            makeReservation(
                    operation.reservation.getPassenger(),
                    operation.reservation.getTrip(),
                    operation.reservation.getSeat().getSeatNumber()
            );
        }

        System.out.println("[SISTEM] Son işlem geri alındı.");
        return true;
    }


    /**
     * İşlem geçmişi boyutu.
     */
    public int getOperationHistorySize() {
        return operationHistory.size();
    }

    /**
     * Rezervasyonları dosyaya kaydet.
     */
    public void saveReservations() {
        fileManager.saveReservations(activeReservations.values());
    }

    /**
     * Belirli bir rezervasyonu getir.
     */
    public Reservation getReservation(String reservationId) {
        return activeReservations.get(reservationId);
    }

    /**
     * Tüm aktif rezervasyonları getir.
     */
    public Collection<Reservation> getAllReservations() {
        return activeReservations.values();
    }

    /**
     * Bekleme listesini getir.
     */
    public List<Passenger> getWaitingList() {
        return waitingQueue.getAll();
    }

    /**
     * Bekleme listesi boş mu?
     */
    public boolean isWaitingQueueEmpty() {
        return waitingQueue.isEmpty();
    }

    /**
     * Bekleme listesi boyutu.
     */
    public int getWaitingQueueSize() {
        return waitingQueue.size();
    }

    /**
     * Belirli bir yolcunun mevcut rezervasyonlarını getir.
     */
    public List<Reservation> getReservationsByPassenger(Passenger passenger) {
        List<Reservation> result = new ArrayList<>();
        for (Reservation res : activeReservations.values()) {
            if (res.getPassenger().getId().equals(passenger.getId())) {
                result.add(res);
            }
        }
        return result;
    }
}
