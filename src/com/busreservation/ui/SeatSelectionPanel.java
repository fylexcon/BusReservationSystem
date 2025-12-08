package com.busreservation.ui;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.geometry.Insets;
import javafx.scene.control.Separator;
import javafx.geometry.Pos;
import com.busreservation.model.Seat;
import com.busreservation.model.ReservationStatus;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/**
 * Koltuk seçim paneli (geliştirilmiş).
 * Gerçek otobüs düzeni: 2 (A, B) + koridor + 2 (C, D)
 * 20 sıra x 4 koltuk = 80 koltuk (sistem 40 olacak şekilde ayarlanabilir)
 *
 * Koltuk seçimi:
 * - 1. Tıklama: Koltuk seçili (mavi)
 * - 2. Tıklama: Seçim iptal (yeşil/boş)
 */
public class SeatSelectionPanel extends VBox {
    private ScrollPane gridScrollPane;
    private GridPane seatGrid;
    private Map<Integer, Button> seatButtons;
    private Map<Integer, Seat> seatDataMap; // Stores REAL data
    private int selectedSeatNumber;
    private Consumer<Integer> onSeatSelected;
    private Label selectedSeatLabel;

    public SeatSelectionPanel() {
        this.seatButtons = new HashMap<>();
        this.seatDataMap = new HashMap<>();
        this.selectedSeatNumber = -1;

        this.setPadding(new Insets(15));
        this.setSpacing(10);
        this.setStyle("-fx-border-color: #e0e0e0; -fx-border-radius: 10; -fx-border-width: 1;");

        // Initialize empty
        initializeUI(0);
    }

    private void initializeUI(int i) {
        // Başlık
        Label titleLabel = new Label("🚌 Koltuk Düzeni");
        titleLabel.setStyle("-fx-font-size: 16; -fx-font-weight: bold;");

        // İstatistikler
        HBox statsBox = new HBox(20);
        statsBox.setPadding(new Insets(10));
        statsBox.setStyle("-fx-background-color: #f0f0f0; -fx-border-radius: 5;");

        Label availableLabel = new Label("🟢 Boş");
        availableLabel.setStyle("-fx-font-size: 12;");

        Label reservedLabel = new Label("🔴 Rezerve");
        reservedLabel.setStyle("-fx-font-size: 12;");

        Label selectedLabel = new Label("🔵 Seçilmiş");
        selectedLabel.setStyle("-fx-font-size: 12;");

        Label waitingLabel = new Label("🟡 Bekleme");
        waitingLabel.setStyle("-fx-font-size: 12;");

        statsBox.getChildren().addAll(availableLabel, reservedLabel, selectedLabel, waitingLabel);

        // Seçilmiş Koltuk Gösterimi
        selectedSeatLabel = new Label("Henüz koltuk seçilmedi");
        selectedSeatLabel.setStyle("-fx-font-size: 13; -fx-font-weight: bold; -fx-text-fill: #2196F3;");

        // Grid oluştur (gerçek otobüs düzeni)
        seatGrid = new GridPane();
        seatGrid.setHgap(8);
        seatGrid.setVgap(8);
        seatGrid.setAlignment(Pos.CENTER);
        seatGrid.setPadding(new Insets(20));
        seatGrid.setStyle("-fx-background-color: #ffffff; -fx-border-radius: 10; -fx-border-width: 1; -fx-border-color: #cccccc;");

        // Sıra numaraları (sol taraf)
        for (int row = 0; row < 20; row++) {
            Label rowLabel = new Label(String.valueOf(row + 1));
            rowLabel.setStyle("-fx-font-weight: bold; -fx-text-alignment: center;");
            rowLabel.setPrefWidth(30);
            seatGrid.add(rowLabel, 0, row);
        }

        // Koltukları oluştur: A, B | koridor | C, D
        for (int row = 0; row < 20; row++) {
            // Sol taraf: A (sütun 1), B (sütun 2)
            for (int col = 0; col < 2; col++) {
                int seatNumber = row * 4 + col + 1;  // 1-80 arası
                // Sistem 40 koltuk olacak şekilde ayarla
                if (seatNumber <= 40) {
                    Button seatButton = createSeatButton(seatNumber, row, col + 1);
                    seatButtons.put(seatNumber, seatButton);
                    seatGrid.add(seatButton, col + 1, row);
                }
            }

            // Koridor (sütun 3 - boş)
            Label corridor = new Label();
            seatGrid.add(corridor, 3, row);

            // Sağ taraf: C (sütun 4), D (sütun 5)
            for (int col = 2; col < 4; col++) {
                int seatNumber = row * 4 + col + 1;  // 41-80 arası (sistem için: 21-40)
                // Sistem 40 koltuk olacak şekilde ayarla
                if (seatNumber - 40 <= 40 && seatNumber > 40) {
                    // Seatnumber'ı 21-40 aralığına çevir
                    int adjustedNumber = seatNumber - 40;
                    Button seatButton = createSeatButton(adjustedNumber, row, col + 1);
                    seatButtons.put(adjustedNumber, seatButton);
                    seatGrid.add(seatButton, col + 1, row);
                } else if (seatNumber <= 40) {
                    int adjustedNumber = 20 + row * 2 + (col - 2) + 1;
                    if (adjustedNumber <= 40) {
                        Button seatButton = createSeatButton(adjustedNumber, row, col + 1);
                        seatButtons.put(adjustedNumber, seatButton);
                        seatGrid.add(seatButton, col + 1, row);
                    }
                }
            }
        }

        // Layout
        VBox seatContainer = new VBox(5);
        seatContainer.setAlignment(Pos.CENTER);
        seatContainer.getChildren().addAll(
                new Label("Pilot"),
                seatGrid,
                new Label("Kapı")
        );

        this.getChildren().addAll(
                titleLabel,
                statsBox,
                selectedSeatLabel,
                new Separator(),
                seatContainer
        );
    }

    /**
     * Koltuk butonu oluştur - Toggle seçim sistemi
     */
    private Button createSeatButton(int seatNumber, int row, int col) {
        Button button = new Button(String.valueOf(seatNumber));
        button.setPrefWidth(45);
        button.setPrefHeight(45);
        button.setStyle(getSeatButtonStyle(ReservationStatus.AVAILABLE));
        button.setStyle(button.getStyle() + "; -fx-font-size: 11; -fx-font-weight: bold;");

        // Çift tıklama ya da tek tıklama sistem
        button.setOnMouseClicked(event -> {
            Seat seat = getCurrentSeat(seatNumber);
            if (seat == null) return;

            if (!seat.isAvailable()) {
                showAlert("Bu koltuk zaten dolu veya beklemeye alınmış!");
                return;
            }

            // Toggle: Seçiliyse deseçili yap, değilse seçili yap
            if (selectedSeatNumber == seatNumber) {
                // Deseçili yap
                selectedSeatNumber = -1;
                button.setStyle(getSeatButtonStyle(ReservationStatus.AVAILABLE));
                selectedSeatLabel.setText("Henüz koltuk seçilmedi");
                if (onSeatSelected != null) {
                    onSeatSelected.accept(-1);
                }
            } else {
                // Önceki seçimi kaldır
                if (selectedSeatNumber > 0 && seatButtons.containsKey(selectedSeatNumber)) {
                    Button prevButton = seatButtons.get(selectedSeatNumber);
                    prevButton.setStyle(getSeatButtonStyle(ReservationStatus.AVAILABLE));
                }

                // Yeni koltuk seçili yap
                selectedSeatNumber = seatNumber;
                button.setStyle(getSeatButtonStyle(ReservationStatus.RESERVED) +
                        "; -fx-background-color: #4169E1;");
                selectedSeatLabel.setText(String.format("✅ Seçilmiş Koltuk: %d (Sıra: %d)",
                        seatNumber, row + 1));

                if (onSeatSelected != null) {
                    onSeatSelected.accept(selectedSeatNumber);
                }
            }
        });

        return button;
    }

    /**
     * Mevcut koltuk nesnesi getir (dummy)
     */
    private Seat getCurrentSeat(int seatNumber) {
        // Basit dummy implementation
        return new Seat(seatNumber);
    }

    /**
     * Koltuk durumuna göre stil belirle
     */
    private String getSeatButtonStyle(ReservationStatus status) {
        String color;
        String textColor = "-fx-text-fill: black;";

        switch (status) {
            case AVAILABLE:
                color = "#90EE90";  // Yeşil
                break;
            case RESERVED:
                color = "#FF6B6B";  // Kırmızı
                textColor = "-fx-text-fill: white;";
                break;
            case WAITING:
                color = "#FFD700";  // Sarı
                break;
            default:
                color = "#90EE90";
        }

        return String.format(
                "-fx-background-color: %s; %s -fx-border-radius: 5; -fx-border-width: 2; -fx-border-color: #333333;",
                color, textColor
        );
    }

    /**
     * Tüm koltukları güncelle
     */
    public void displaySeats(List<Seat> seats) {
        seatGrid.getChildren().clear();
        seatButtons.clear();
        selectedSeatNumber = -1;
        selectedSeatLabel.setText("Henüz koltuk seçilmedi");
        initializeUI(0);
    }

    /**
     * Belirli bir koltuk durumunu güncelle
     */
    public void updateSeatStatus(int seatNumber, ReservationStatus status) {
        Button button = seatButtons.get(seatNumber);
        if (button != null) {
            if (selectedSeatNumber == seatNumber) {
                // Seçili koltuk güncelleniyorsa, seçimi kaldır
                selectedSeatNumber = -1;
                selectedSeatLabel.setText("Henüz koltuk seçilmedi");
            }
            button.setStyle(getSeatButtonStyle(status));
        }
    }

    public int getSelectedSeatNumber() {
        return selectedSeatNumber;
    }

    public void setOnSeatSelected(Consumer<Integer> callback) {
        this.onSeatSelected = callback;
    }

    private void showAlert(String message) {
        System.out.println("[UYARI] " + message);
    }

    public void updateAllSeats(List<Seat> seats) {
        for (Seat seat : seats) {
            updateSeatStatus(seat.getSeatNumber(), seat.getStatus());
        }
    }
}