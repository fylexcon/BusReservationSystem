package com.busreservation.utils;

/**
 * Sistemde kullanılan sabitler.
 */
public class Constants {
    // UI Constants
    public static final int WINDOW_WIDTH = 1200;
    public static final int WINDOW_HEIGHT = 850;
    public static final String WINDOW_TITLE = "Otobüs Bileti Rezervasyon Sistemi v2.0";

    // Bus Constants
    public static final int SEATS_PER_BUS = 40;  // 2 sıra x 20 koltuk
    public static final int SEATS_PER_ROW = 2;   // Solda 1, sağda 1
    public static final int ROWS = 20;           // 20 sıra

    // Color Constants (JavaFX)
    public static final String COLOR_AVAILABLE = "#90EE90";    // Açık yeşil (boş)
    public static final String COLOR_RESERVED = "#FF6B6B";     // Kırmızı (rezerve)
    public static final String COLOR_WAITING = "#FFD700";      // Sarı (beklemeye alınmış)
    public static final String COLOR_SELECTED = "#4169E1";     // Mavi (seçilmiş)

    // Style Constants
    public static final int BUTTON_WIDTH = 50;
    public static final int BUTTON_HEIGHT = 50;
    public static final int BUTTON_SPACING = 5;

    // Data Constants
    public static final String DATA_DIRECTORY = "./data";
    public static final String RESERVATIONS_FILE = DATA_DIRECTORY + "/reservations.txt";
}
