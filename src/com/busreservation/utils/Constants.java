package com.busreservation.utils;

public class Constants {
    // UI Constants
    public static final int WINDOW_WIDTH = 1400;
    public static final int WINDOW_HEIGHT = 900;
    public static final String WINDOW_TITLE = "🚌 Otobüs Bileti Rezervasyon Sistemi v3.0";

    // Bus Constants
    public static final int SEATS_PER_BUS = 40;
    public static final int SEATS_PER_ROW = 2;
    public static final int ROWS = 20;

    // Colors
    public static final String COLOR_AVAILABLE = "#90EE90";
    public static final String COLOR_RESERVED = "#FF6B6B";
    public static final String COLOR_WAITING = "#FFD700";
    public static final String COLOR_SELECTED = "#4169E1";

    // Style
    public static final int BUTTON_WIDTH = 50;
    public static final int BUTTON_HEIGHT = 50;
    public static final int BUTTON_SPACING = 5;

    // Data
    public static final String DATA_DIRECTORY = "./data";
    public static final String RESERVATIONS_FILE = DATA_DIRECTORY + "/reservations.txt";
}
