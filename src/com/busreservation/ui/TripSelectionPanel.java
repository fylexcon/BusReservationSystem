package com.busreservation.ui;

import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.geometry.Insets;
import com.busreservation.service.BusTripService;
import com.busreservation.service.SeatService;
import com.busreservation.model.BusTrip;
import java.util.function.Consumer;

/**
 * Sefer seçim paneli (geliştirilmiş).
 * Koltuk bilgisi gösteriyor.
 */
public class TripSelectionPanel extends VBox {
    private BusTripService busTripService;
    private SeatService seatService;
    private ListView<BusTrip> tripListView;
    private Label occupancyLabel;
    private Consumer<BusTrip> onTripSelected;

    public TripSelectionPanel(BusTripService busTripService, SeatService seatService) {
        this.busTripService = busTripService;
        this.seatService = seatService;
        this.setPadding(new Insets(15));
        this.setSpacing(10);
        this.setStyle("-fx-border-color: #e0e0e0; -fx-border-radius: 10; -fx-border-width: 1;");

        initializeUI();
    }

    private void initializeUI() {
        // Başlık
        Label titleLabel = new Label("🚌 Mevcut Seferler");
        titleLabel.setStyle("-fx-font-size: 14; -fx-font-weight: bold;");

        // ListView
        tripListView = new ListView<>();
        tripListView.setPrefHeight(300);
        tripListView.getItems().addAll(busTripService.getAllTrips());

        tripListView.setCellFactory(param -> new ListCell<BusTrip>() {
            @Override
            protected void updateItem(BusTrip trip, boolean empty) {
                super.updateItem(trip, empty);
                if (empty || trip == null) {
                    setText(null);
                } else {
                    setText(String.format("%s | %s → %s | %s | ₺%.2f",
                            trip.getTripId(),
                            trip.getStartCity(),
                            trip.getEndCity(),
                            trip.getDepartureTime().toLocalTime(),
                            trip.getPrice()
                    ));
                }
            }
        });

        // Koltuk Bilgisi
        HBox occupancyBox = new HBox(10);
        occupancyBox.setPadding(new Insets(10));
        occupancyBox.setStyle("-fx-background-color: #f0f0f0; -fx-border-radius: 5;");
        Label occupancyTitleLabel = new Label("Koltuk Durumu:");
        occupancyTitleLabel.setStyle("-fx-font-weight: bold;");
        occupancyLabel = new Label("Sefer seçiniz");
        occupancyBox.getChildren().addAll(occupancyTitleLabel, occupancyLabel);

        // Seçim listener'ı
        tripListView.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                updateOccupancyInfo(newVal);
                if (onTripSelected != null) {
                    onTripSelected.accept(newVal);
                }
            }
        });

        this.getChildren().addAll(titleLabel, tripListView, occupancyBox);
    }

    private void updateOccupancyInfo(BusTrip trip) {
        if (seatService != null) {
            int total = seatService.getTotalSeatsCount();
            int available = seatService.getAvailableSeatsCount();
            int occupied = total - available;
            double percentage = (double) occupied / total * 100;

            occupancyLabel.setText(String.format(
                    "📊 Dolu: %d | Boş: %d | Doluluk: %.1f%%",
                    occupied, available, percentage
            ));
        }
    }

    public void setOnTripSelected(Consumer<BusTrip> callback) {
        this.onTripSelected = callback;
    }

    public void selectTrip(BusTrip trip) {
        tripListView.getSelectionModel().select(trip);
    }


    public BusTrip getSelectedTrip() {
        return tripListView.getSelectionModel().getSelectedItem();
    }

    public void setSeatService(SeatService seatService) {
        this.seatService = seatService;
    }
}
