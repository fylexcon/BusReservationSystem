package com.busreservation.utils;

import javafx.scene.Scene;

/**
 * Tema yönetimi sınıfı (Light/Dark mode).
 */
public class ThemeManager {
    private static boolean isDarkMode = false;

    public static final String LIGHT_STYLE = """
        .root {
            -fx-font-family: 'Segoe UI', Arial;
            -fx-base: #f5f5f5;
            -fx-control-inner-background: #ffffff;
            -fx-text-fill: #000000;
        }
        .text-field, .text-area {
            -fx-control-inner-background: #ffffff;
            -fx-text-fill: #000000;
            -fx-padding: 8;
            -fx-font-size: 11;
        }
        .combo-box, .list-view {
            -fx-control-inner-background: #ffffff;
            -fx-text-fill: #000000;
        }
        .button {
            -fx-text-fill: white;
            -fx-font-weight: bold;
            -fx-padding: 10;
            -fx-border-radius: 5;
        }
        .label {
            -fx-text-fill: #000000;
        }
        """;

    public static final String DARK_STYLE = """
        .root {
            -fx-font-family: 'Segoe UI', Arial;
            -fx-base: #2b2b2b;
            -fx-control-inner-background: #1e1e1e;
            -fx-text-fill: #ffffff;
        }
        .text-field, .text-area {
            -fx-control-inner-background: #3a3a3a;
            -fx-text-fill: #ffffff;
            -fx-padding: 8;
            -fx-font-size: 11;
        }
        .combo-box, .list-view {
            -fx-control-inner-background: #3a3a3a;
            -fx-text-fill: #ffffff;
        }
        .button {
            -fx-text-fill: white;
            -fx-font-weight: bold;
            -fx-padding: 10;
            -fx-border-radius: 5;
        }
        .label {
            -fx-text-fill: #ffffff;
        }
        """;

    public static void applyTheme(Scene scene) {
        scene.getStylesheets().clear();
        if (isDarkMode) {
            scene.getRoot().setStyle(DARK_STYLE);
        } else {
            scene.getRoot().setStyle(LIGHT_STYLE);
        }
    }

    public static void toggleTheme(Scene scene) {
        isDarkMode = !isDarkMode;
        applyTheme(scene);
    }

    public static boolean isDarkMode() {
        return isDarkMode;
    }

    public static void setDarkMode(boolean dark) {
        isDarkMode = dark;
    }
}
