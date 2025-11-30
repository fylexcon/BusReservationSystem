package com.busreservation.model;

/**
 * Rezervasyonun mümkün durumlarını tanımlayan enum.
 * - AVAILABLE: Koltuk boş
 * - RESERVED: Koltuk rezerve edilmiş
 * - WAITING: Yolcu bekleme listesinde
 */
public enum ReservationStatus {
    AVAILABLE("Boş"),
    RESERVED("Rezerve Edilmiş"),
    WAITING("Bekleme Listesinde");

    private final String turkishName;

    ReservationStatus(String turkishName) {
        this.turkishName = turkishName;
    }

    public String getTurkishName() {
        return turkishName;
    }
}
