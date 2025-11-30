package com.busreservation.ui;

import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import com.busreservation.service.ReservationService;
import com.busreservation.model.*;
import java.util.List;
import java.util.Optional;

/**
 * Rezervasyon formu paneli.
 * Yolcu bilgilerini alır, rezervasyon yapar, iptal eder, geri alma yapar.
 */
public class ReservationPanel extends VBox {
    private ReservationService reservationService;
    private SeatSelectionPanel seatSelectionPanel;
    private BusTrip selectedTrip;

    // Form bileşenleri
    private TextField nameField;
    private TextField lastNameField;
    private TextField idField;
    private TextField phoneField;
    private Button reserveButton;
    private Button cancelButton;
    private Button undoButton;
    private TextArea reservationListArea;
    private TextArea waitingListArea;
    private ComboBox<String> reservationComboBox;

    public ReservationPanel(ReservationService reservationService, SeatSelectionPanel seatSelectionPanel) {
        this.reservationService = reservationService;
        this.seatSelectionPanel = seatSelectionPanel;
        this.setPadding(new Insets(10));
        this.setSpacing(10);
        this.setStyle("-fx-border-color: #cccccc; -fx-border-width: 1;");

        // UI bileşenlerini oluştur
        initializeUI();
    }

    /**
     * UI bileşenlerini oluştur.
     */
    private void initializeUI() {
        // Başlık
        Label formTitle = new Label("Rezervasyon Formu");
        formTitle.setStyle("-fx-font-size: 14; -fx-font-weight: bold;");

        // Yolcu bilgileri
        Label passLabel = new Label("Yolcu Bilgileri:");
        passLabel.setStyle("-fx-font-weight: bold;");

        nameField = new TextField();
        nameField.setPromptText("Adınız");

        lastNameField = new TextField();
        lastNameField.setPromptText("Soyadınız");

        idField = new TextField();
        idField.setPromptText("Kimlik Numarası");

        phoneField = new TextField();
        phoneField.setPromptText("Telefon Numarası");

        // Butonlar
        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER);

        reserveButton = new Button("Rezervasyon Yap");
        reserveButton.setPrefWidth(120);
        reserveButton.setStyle("-fx-font-size: 12; -fx-padding: 8;");
        reserveButton.setOnAction(event -> handleReservation());

        cancelButton = new Button("İptal Et");
        cancelButton.setPrefWidth(120);
        cancelButton.setStyle("-fx-font-size: 12; -fx-padding: 8;");
        cancelButton.setOnAction(event -> handleCancel());

        undoButton = new Button("Geri Al (Undo)");
        undoButton.setPrefWidth(120);
        undoButton.setStyle("-fx-font-size: 12; -fx-padding: 8; -fx-background-color: #FFD700;");
        undoButton.setOnAction(event -> handleUndo());

        buttonBox.getChildren().addAll(reserveButton, cancelButton, undoButton);

        // Rezervasyon listesi
        Label resListLabel = new Label("Aktif Rezervasyonlar:");
        resListLabel.setStyle("-fx-font-weight: bold;");

        reservationComboBox = new ComboBox<>();
        reservationComboBox.setPrefWidth(280);
        reservationComboBox.setPromptText("Iptal etmek için seç...");

        reservationListArea = new TextArea();
        reservationListArea.setPrefHeight(120);
        reservationListArea.setEditable(false);
        reservationListArea.setWrapText(true);

        // Bekleme listesi
        Label waitingLabel = new Label("Bekleme Listesi:");
        waitingLabel.setStyle("-fx-font-weight: bold;");

        waitingListArea = new TextArea();
        waitingListArea.setPrefHeight(80);
        waitingListArea.setEditable(false);
        waitingListArea.setWrapText(true);

        // Hepsini ekle
        this.getChildren().addAll(
                formTitle,
                new Separator(),
                passLabel,
                nameField,
                lastNameField,
                idField,
                phoneField,
                buttonBox,
                new Separator(),
                resListLabel,
                reservationComboBox,
                reservationListArea,
                waitingLabel,
                waitingListArea
        );
    }

    /**
     * Rezervasyon yap.
     */
    private void handleReservation() {
        // Kontrol et: form dolu mu?
        if (nameField.getText().isEmpty() || lastNameField.getText().isEmpty() ||
                idField.getText().isEmpty() || phoneField.getText().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Uyarı", "Lütfen tüm alanları doldurunuz!");
            return;
        }

        // Kontrol et: sefer seçildi mi?
        if (selectedTrip == null) {
            showAlert(Alert.AlertType.WARNING, "Uyarı", "Lütfen bir sefer seçiniz!");
            return;
        }

        // Kontrol et: koltuk seçildi mi?
        int seatNumber = seatSelectionPanel.getSelectedSeatNumber();
        if (seatNumber <= 0) {
            showAlert(Alert.AlertType.WARNING, "Uyarı", "Lütfen bir koltuk seçiniz!");
            return;
        }

        // Yolcu nesnesi oluştur
        Passenger passenger = new Passenger(
                idField.getText(),
                nameField.getText(),
                lastNameField.getText(),
                phoneField.getText()
        );

        // Rezervasyon yap
        Reservation reservation = reservationService.makeReservation(passenger, selectedTrip, seatNumber);

        if (reservation != null) {
            if (reservation.getStatus() == ReservationStatus.RESERVED) {
                showAlert(Alert.AlertType.INFORMATION, "Başarılı",
                        "Rezervasyon başarıyla yapıldı!\nRezervasyon #: " + reservation.getReservationId());
                seatSelectionPanel.updateSeatStatus(seatNumber, ReservationStatus.RESERVED);
            } else {
                showAlert(Alert.AlertType.INFORMATION, "Bilgi",
                        "Koltuk dolu. Bekleme listesine eklendi!");
            }

            // Formu temizle
            clearForm();

            // Listeleri güncelle
            refreshReservationLists();
        }
    }

    /**
     * Rezervasyonu iptal et.
     */
    private void handleCancel() {
        String selectedResId = reservationComboBox.getValue();

        if (selectedResId == null || selectedResId.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Uyarı", "Lütfen iptal etmek için bir rezervasyon seçiniz!");
            return;
        }

        // Onay iste
        Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmAlert.setTitle("Onay");
        confirmAlert.setContentText("Bu rezervasyonu iptal etmek istediğinizden emin misiniz?");
        Optional<ButtonType> result = confirmAlert.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            boolean success = reservationService.cancelReservation(selectedResId);
            if (success) {
                showAlert(Alert.AlertType.INFORMATION, "Başarılı", "Rezervasyon iptal edildi.");
                refreshReservationLists();
            } else {
                showAlert(Alert.AlertType.ERROR, "Hata", "Rezervasyon iptal edilemedi.");
            }
        }
    }

    /**
     * Son işlemi geri al (Undo).
     */
    private void handleUndo() {
        if (reservationService.getOperationHistorySize() == 0) {
            showAlert(Alert.AlertType.INFORMATION, "Bilgi", "Geri almak için işlem yok.");
            return;
        }

        boolean success = reservationService.undoLastOperation();
        if (success) {
            showAlert(Alert.AlertType.INFORMATION, "Başarılı", "Son işlem geri alındı.");
            refreshReservationLists();
        }
    }

    /**
     * Formu temizle.
     */
    private void clearForm() {
        nameField.clear();
        lastNameField.clear();
        idField.clear();
        phoneField.clear();
    }

    /**
     * Rezervasyon ve bekleme listelerini güncelle.
     */
    private void refreshReservationLists() {
        if (reservationService == null) {
            return;
        }

        // ComboBox'u güncelle
        reservationComboBox.getItems().clear();
        for (Reservation res : reservationService.getAllReservations()) {
            reservationComboBox.getItems().add(res.getReservationId() + " - " +
                    res.getPassenger().getFirstName() + " " + res.getPassenger().getLastName());
        }

        // Aktif rezervasyonları göster
        StringBuilder resText = new StringBuilder();
        for (Reservation res : reservationService.getAllReservations()) {
            resText.append(res.toString()).append("\n");
        }
        reservationListArea.setText(resText.toString().isEmpty() ? "Henüz rezervasyon yok." : resText.toString());

        // Bekleme listesini göster
        StringBuilder waitText = new StringBuilder();
        List<Passenger> waitingPassengers = reservationService.getWaitingList();
        if (waitingPassengers.isEmpty()) {
            waitText.append("Bekleme listesi boş.");
        } else {
            int position = 1;
            for (Passenger p : waitingPassengers) {
                waitText.append(position++).append(". ").append(p).append("\n");
            }
        }
        waitingListArea.setText(waitText.toString());
    }

    /**
     * Uyarı göster.
     */
    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    /**
     * Seçilmiş seferi ayarla.
     */
    public void setSelectedTrip(BusTrip trip) {
        this.selectedTrip = trip;
        refreshReservationLists();
    }

    /**
     * ReservationService'i ayarla.
     */
    public void setReservationService(ReservationService service) {
        this.reservationService = service;
    }
}
