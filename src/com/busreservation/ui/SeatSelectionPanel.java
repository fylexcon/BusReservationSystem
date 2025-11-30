package com.busreservation.ui;
import javafx.scene.control.Alert;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Alert;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import com.busreservation.model.Seat;
import com.busreservation.model.ReservationStatus;
import com.busreservation.utils.Constants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/**
 * Koltuk seçim paneli.
 * Koltuk düzenini 2 sütun x 20 sıra olarak gösterir.
 * Boş koltuklar yeşil, rezerve edilenler kırmızı, beklemeye alınanlar sarı.
 */
public class SeatSelectionPanel extends VBox {
    private GridPane seatGrid;
    private Map<Integer, Button> seatButtons;
    private int selectedSeatNumber;
    private Consumer<Integer> onSeatSelected;

    public SeatSelectionPanel() {
        this.seatButtons = new HashMap<>();
        this.selectedSeatNumber = -1;
        this.setPadding(new Insets(10));
        this.setSpacing(10);
        this.setStyle("-fx-border-color: #cccccc; -fx-border-width: 1;");

        // Başlık
        Label titleLabel = new Label("Koltuk Düzeni");
        titleLabel.setStyle("-fx-font-size: 14; -fx-font-weight: bold;");

        // Grid oluştur
        seatGrid = new GridPane();
        seatGrid.setHgap(10);
        seatGrid.setVgap(10);
        seatGrid.setAlignment(Pos.CENTER);
        seatGrid.setPadding(new Insets(10));

        this.getChildren().addAll(titleLabel, seatGrid);
    }

    /**
     * Koltukları GridPane'de göster.
     * Layout: 20 sıra, 2 sütun (solda 1 aisle, sağda 1 aisle)
     */
    public void displaySeats(List<Seat> seats) {
        seatGrid.getChildren().clear();
        seatButtons.clear();

        int row = 0;
        for (Seat seat : seats) {
            int seatNumber = seat.getSeatNumber();

            // Sıra ve sütun hesapla
            int gridRow = (seatNumber - 1) / 2;
            int gridCol = (seatNumber - 1) % 2;

            // Koltuk butonunu oluştur
            Button seatButton = createSeatButton(seat);
            seatButtons.put(seatNumber, seatButton);

            seatGrid.add(seatButton, gridCol, gridRow);
        }
    }

    /**
     * Tek bir koltuk için buton oluştur.
     */
    private Button createSeatButton(Seat seat) {
        Button button = new Button(String.valueOf(seat.getSeatNumber()));
        button.setPrefWidth(Constants.BUTTON_WIDTH);
        button.setPrefHeight(Constants.BUTTON_HEIGHT);
        button.setStyle(getSeatButtonStyle(seat.getStatus()));

        button.setOnAction(event -> {
            if (seat.isAvailable()) {
                selectedSeatNumber = seat.getSeatNumber();
                if (onSeatSelected != null) {
                    onSeatSelected.accept(selectedSeatNumber);
                }
                // Seçilmiş koltukları vurgula
                updateSeatButtonStyle(button, ReservationStatus.RESERVED);
            } else {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Uyarı");
                alert.setContentText("Bu koltuk zaten rezerve edilmiş veya beklemeye alınmış.");
                alert.showAndWait();
            }
        });

        return button;
    }

    /**
     * Koltuk durumuna göre renk belirle.
     */
    private String getSeatButtonStyle(ReservationStatus status) {
        String color;
        switch (status) {
            case AVAILABLE:
                color = Constants.COLOR_AVAILABLE;
                break;
            case RESERVED:
                color = Constants.COLOR_RESERVED;
                break;
            case WAITING:
                color = Constants.COLOR_WAITING;
                break;
            default:
                color = Constants.COLOR_AVAILABLE;
        }
        return "-fx-background-color: " + color + "; -fx-font-weight: bold;";
    }

    /**
     * Buton stilini güncelle.
     */
    private void updateSeatButtonStyle(Button button, ReservationStatus status) {
        button.setStyle(getSeatButtonStyle(status));
    }

    /**
     * Seçilmiş koltuk numarasını getir.
     */
    public int getSelectedSeatNumber() {
        return selectedSeatNumber;
    }

    /**
     * Koltuk seçimi event listener'ı ayarla.
     */
    public void setOnSeatSelected(Consumer<Integer> callback) {
        this.onSeatSelected = callback;
    }

    /**
     * Belirli bir koltuk butonunun stilini güncelle.
     */
    public void updateSeatStatus(int seatNumber, ReservationStatus status) {
        Button button = seatButtons.get(seatNumber);
        if (button != null) {
            updateSeatButtonStyle(button, status);
        }
    }

    /**
     * Tüm koltuk butonlarını güncelle.
     */
    public void updateAllSeats(List<Seat> seats) {
        for (Seat seat : seats) {
            updateSeatStatus(seat.getSeatNumber(), seat.getStatus());
        }
    }
}
