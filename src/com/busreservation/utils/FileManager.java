package com.busreservation.utils;

import com.busreservation.model.*;
import java.io.*;
import java.util.*;

/**
 * Dosya yönetimi sınıfı.
 * Rezervasyonları JSON formatında kaydeder ve yükler.
 *
 * Dosya konumu: ./data/reservations.txt
 */
public class FileManager {
    private static final String DATA_DIR = "./data";
    private static final String RESERVATIONS_FILE = DATA_DIR + "/reservations.txt";

    // Constructor
    public FileManager() {
        // Data klasörü yoksa oluştur
        File dataDir = new File(DATA_DIR);
        if (!dataDir.exists()) {
            dataDir.mkdirs();
        }
    }

    /**
     * Tüm rezervasyonları dosyaya kaydet.
     * Format: Her satırda bir rezervasyon (basit CSV formatı)
     */
    public void saveReservations(Collection<Reservation> reservations) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(RESERVATIONS_FILE))) {
            for (Reservation res : reservations) {
                // Format: ResID|PassengerID|FirstName|LastName|Phone|TripID|SeatNumber|Status|DateTime
                String line = String.format("%s|%s|%s|%s|%s|%s|%d|%s|%s",
                        res.getReservationId(),
                        res.getPassenger().getId(),
                        res.getPassenger().getFirstName(),
                        res.getPassenger().getLastName(),
                        res.getPassenger().getPhoneNumber(),
                        res.getTrip().getTripId(),
                        res.getSeat().getSeatNumber(),
                        res.getStatus().name(),
                        res.getReservationTime().toString()
                );
                writer.println(line);
            }
            System.out.println("[DOSYA] Rezervasyonlar kaydedildi: " + RESERVATIONS_FILE);
        } catch (IOException e) {
            System.err.println("[HATA] Rezervasyonlar kaydedilemedi: " + e.getMessage());
        }
    }

    /**
     * Dosyadan tüm rezervasyonları yükle.
     */
    public List<String> loadReservationLines() {
        List<String> lines = new ArrayList<>();
        File file = new File(RESERVATIONS_FILE);

        if (!file.exists()) {
            System.out.println("[DOSYA] Eski rezervasyon dosyası bulunamadı.");
            return lines;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
            System.out.println("[DOSYA] " + lines.size() + " rezervasyon yüklendi.");
        } catch (IOException e) {
            System.err.println("[HATA] Rezervasyonlar yüklenemedi: " + e.getMessage());
        }

        return lines;
    }

    /**
     * Dosya yolunu getir (test amaçlı).
     */
    public static String getReservationsFilePath() {
        return RESERVATIONS_FILE;
    }
}
