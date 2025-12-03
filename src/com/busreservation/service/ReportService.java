package com.busreservation.service;

import com.busreservation.model.*;
import java.time.*;
import java.util.*;

/**
 * Raporlama servisi.
 * Günlük, haftalık satış raporları.
 */
public class ReportService {
    private ReservationService reservationService;

    public ReportService(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    /**
     * Günlük rapor: bugün kaç rezervasyon yapıldı?
     */
    public Map<String, Object> getDailyReport() {
        LocalDateTime today = LocalDateTime.now();
        LocalDateTime startOfDay = today.withHour(0).withMinute(0).withSecond(0);
        LocalDateTime endOfDay = today.withHour(23).withMinute(59).withSecond(59);

        long reservationCount = 0;
        double totalRevenue = 0;

        for (Reservation res : reservationService.getAllReservations()) {
            LocalDateTime resTime = res.getReservationTime();
            if (resTime.isAfter(startOfDay) && resTime.isBefore(endOfDay)) {
                reservationCount++;
                totalRevenue += res.getTrip().getPrice();
            }
        }

        Map<String, Object> report = new HashMap<>();
        report.put("tarih", today.toLocalDate().toString());
        report.put("reservasyon_sayısı", reservationCount);
        report.put("toplam_gelir", totalRevenue);
        report.put("ortalama_bilet_fiyatı",
                reservationCount > 0 ? totalRevenue / reservationCount : 0);

        return report;
    }

    /**
     * Haftalık rapor.
     */
    public Map<String, Object> getWeeklyReport() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime weekAgo = now.minusWeeks(1);

        long reservationCount = 0;
        double totalRevenue = 0;

        for (Reservation res : reservationService.getAllReservations()) {
            if (res.getReservationTime().isAfter(weekAgo)) {
                reservationCount++;
                totalRevenue += res.getTrip().getPrice();
            }
        }

        Map<String, Object> report = new HashMap<>();
        report.put("dönem", "Son 7 gün");
        report.put("reservasyon_sayısı", reservationCount);
        report.put("toplam_gelir", totalRevenue);
        report.put("günlük_ortalama",
                reservationCount > 0 ? totalRevenue / 7 : 0);

        return report;
    }

    /**
     * Sefer başına rapor.
     */
    public Map<String, Integer> getTripOccupancyReport() {
        Map<String, Integer> occupancy = new HashMap<>();

        for (Reservation res : reservationService.getAllReservations()) {
            String tripId = res.getTrip().getTripId();
            occupancy.put(tripId, occupancy.getOrDefault(tripId, 0) + 1);
        }

        return occupancy;
    }
}
