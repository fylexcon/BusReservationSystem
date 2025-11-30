package com.busreservation.ui;

import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
import com.busreservation.service.BusTripService;
import com.busreservation.model.BusTrip;
import java.util.function.Consumer;

/**
 * Sefer seçim paneli.
 * Tüm seferleri listeler ve seçim işlemini yönetir.
 */
public class TripSelectionPanel extends VBox {
    private BusTripService busTripService;
    private ListView<BusTrip> tripListView;
    private Consumer<BusTrip> onTripSelected;

    public TripSelectionPanel(BusTripService busTripService) {
        this.busTripService = busTripService;
        this.setPadding(new Insets(10));
        this.setSpacing(10);
        this.setStyle("-fx-border-color: #cccccc; -fx-border-width: 1;");

        // Başlık
        Label titleLabel = new Label("Mevcut Seferler");
        titleLabel.setStyle("-fx-font-size: 14; -fx-font-weight: bold;");

        // ListView oluştur
        tripListView = new ListView<>();
        tripListView.setPrefHeight(300);
        tripListView.getItems().addAll(busTripService.getAllTrips());

        // Seçim event listener'ı
        tripListView.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null && onTripSelected != null) {
                onTripSelected.accept(newVal);
            }
        });

        this.getChildren().addAll(titleLabel, tripListView);
    }

    public void setOnTripSelected(Consumer<BusTrip> callback) {
        this.onTripSelected = callback;
    }
}
