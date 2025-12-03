package com.busreservation.ui;

import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import com.busreservation.service.ReservationService;
import com.busreservation.model.*;
import com.busreservation.utils.ValidationUtils;
import java.util.List;
import java.util.Optional;

/**
 * Rezervasyon formu paneli.
 * - Ad, soyad, TC, telefon validasyonu
 * - Ülke kodu seçimi
 * - Bekleme listesi ve aktif rezervasyonların gösterimi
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
    private ComboBox<String> countryCodeCombo;
    private Button reserveButton;
    private Button cancelButton;
    private Button undoButton;
    private TextArea reservationListArea;
    private TextArea waitingListArea;
    private ComboBox<String> reservationComboBox;
    private Label statusLabel;
    private Label validationLabel;

    public ReservationPanel(ReservationService reservationService, SeatSelectionPanel seatSelectionPanel) {
        this.reservationService = reservationService;
        this.seatSelectionPanel = seatSelectionPanel;
        this.setPadding(new Insets(15));
        this.setSpacing(10);
        this.setStyle("-fx-border-color: #e0e0e0; -fx-border-radius: 10; -fx-border-width: 1;");

        initializeUI();
    }

    private void initializeUI() {
        Label formTitle = new Label("🎫 Rezervasyon Formu");
        formTitle.setStyle("-fx-font-size: 16; -fx-font-weight: bold;");

        Label passLabel = new Label("👤 Yolcu Bilgileri:");
        passLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 13;");

        validationLabel = new Label("");
        validationLabel.setStyle("-fx-font-size: 11; -fx-text-fill: #FF6B6B;");

        // Ad
        HBox nameBox = new HBox(10);
        nameBox.setPadding(new Insets(5));
        Label nameLabel = new Label("Ad:");
        nameLabel.setPrefWidth(120);
        nameField = createStyledTextField("Adınız");
        nameField.setOnKeyReleased(e -> validateForm());
        nameBox.getChildren().addAll(nameLabel, nameField);

        // Soyad
        HBox lastNameBox = new HBox(10);
        lastNameBox.setPadding(new Insets(5));
        Label lastNameLabel = new Label("Soyad:");
        lastNameLabel.setPrefWidth(120);
        lastNameField = createStyledTextField("Soyadınız");
        lastNameField.setOnKeyReleased(e -> validateForm());
        lastNameBox.getChildren().addAll(lastNameLabel, lastNameField);

        // TC
        HBox idBox = new HBox(10);
        idBox.setPadding(new Insets(5));
        Label idLabel = new Label("TC Kimlik:");
        idLabel.setPrefWidth(120);
        idField = createStyledTextField("11 haneli TC");
        idField.setOnKeyReleased(e -> validateForm());
        idBox.getChildren().addAll(idLabel, idField);

        // Telefon + ülke kodu
        HBox phoneBox = new HBox(10);
        phoneBox.setPadding(new Insets(5));
        Label phoneLabel = new Label("Telefon:");
        phoneLabel.setPrefWidth(120);

        countryCodeCombo = new ComboBox<>();
        countryCodeCombo.getItems().addAll("+90 (TR)", "+1 (US)", "+44 (UK)", "+49 (DE)");
        countryCodeCombo.setValue("+90 (TR)");
        countryCodeCombo.setPrefWidth(90);

        phoneField = createStyledTextField("5551234567");
        phoneField.setPrefWidth(150);
        phoneField.setOnKeyReleased(e -> validateForm());

        phoneBox.getChildren().addAll(phoneLabel, countryCodeCombo, phoneField);

        // Butonlar
        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER);

        reserveButton = createStyledButton("✅ Rezervasyon Yap", "#4CAF50");
        reserveButton.setOnAction(e -> handleReservation());

        cancelButton = createStyledButton("❌ İptal Et", "#f44336");
        cancelButton.setOnAction(e -> handleCancel());

        undoButton = createStyledButton("⟲ Geri Al", "#FF9800");
        undoButton.setOnAction(e -> handleUndo());

        buttonBox.getChildren().addAll(reserveButton, cancelButton, undoButton);

        statusLabel = new Label("Durum: Hazır");
        statusLabel.setStyle("-fx-text-fill: #2196F3; -fx-font-size: 12; -fx-font-weight: bold;");

        // Aktif rezervasyonlar
        Label resListLabel = new Label("📋 Aktif Rezervasyonlar:");
        resListLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 13;");

        reservationComboBox = new ComboBox<>();
        reservationComboBox.setPrefWidth(280);
        reservationComboBox.setPromptText("İptal etmek için seçiniz...");
        reservationComboBox.setStyle(
                "-fx-font-size: 11; -fx-padding: 8; " +
                        "-fx-background-color: #ffffff; -fx-text-fill: #000000;"
        );

        reservationListArea = new TextArea();
        reservationListArea.setPrefHeight(100);
        reservationListArea.setEditable(false);
        reservationListArea.setWrapText(true);
        reservationListArea.setStyle(
                "-fx-control-inner-background: #ffffff; " +
                        "-fx-text-fill: #000000; " +
                        "-fx-font-family: 'Courier New'; " +
                        "-fx-font-size: 10;"
        );

        // Bekleme listesi
        Label waitingTitleLabel = new Label("⏳ Bekleme Listesi");
        waitingTitleLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 13;");

        waitingListArea = new TextArea();
        waitingListArea.setPrefHeight(80);
        waitingListArea.setEditable(false);
        waitingListArea.setWrapText(true);
        waitingListArea.setStyle(
                "-fx-control-inner-background: #FFF8DC; " +
                        "-fx-text-fill: #000000; " +
                        "-fx-font-family: 'Courier New'; " +
                        "-fx-font-size: 10; " +
                        "-fx-border-color: #FFD700; -fx-border-width: 2;"
        );

        VBox content = new VBox(10,
                formTitle,
                new Separator(),
                passLabel,
                validationLabel,
                nameBox,
                lastNameBox,
                idBox,
                phoneBox,
                buttonBox,
                statusLabel,
                new Separator(),
                resListLabel,
                reservationComboBox,
                reservationListArea,
                new Separator(),
                waitingTitleLabel,
                waitingListArea
        );

        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");

        this.getChildren().add(scrollPane);

        // başlangıçta buton kapalı
        reserveButton.setDisable(true);
    }

    private TextField createStyledTextField(String promptText) {
        TextField field = new TextField();
        field.setPromptText(promptText);
        field.setStyle(
                "-fx-padding: 8; " +
                        "-fx-font-size: 11; " +
                        "-fx-background-color: #ffffff; " +
                        "-fx-text-fill: #000000; " +
                        "-fx-border-color: #cccccc; " +
                        "-fx-border-radius: 5;"
        );
        return field;
    }

    private Button createStyledButton(String text, String color) {
        Button button = new Button(text);
        button.setPrefWidth(120);
        button.setStyle(String.format(
                "-fx-font-size: 11; " +
                        "-fx-padding: 8; " +
                        "-fx-background-color: %s; " +
                        "-fx-text-fill: white; " +
                        "-fx-font-weight: bold; " +
                        "-fx-border-radius: 5;",
                color
        ));
        return button;
    }

    // ----------------- VALIDASYON -----------------

    private void validateForm() {
        StringBuilder errors = new StringBuilder();

        if (!ValidationUtils.isValidName(nameField.getText())) {
            errors.append("❌ Ad geçersiz (min 2 karakter, harf olmalı)\n");
        }

        if (!ValidationUtils.isValidName(lastNameField.getText())) {
            errors.append("❌ Soyad geçersiz (min 2 karakter, harf olmalı)\n");
        }

        if (!ValidationUtils.isValidTCNumber(idField.getText())) {
            errors.append("❌ TC Kimlik geçersiz (11 haneli, geçerli format)\n");
        }

        if (!ValidationUtils.isValidPhoneNumber(phoneField.getText())) {
            errors.append("❌ Telefon geçersiz (10 haneli, sadece rakam)\n");
        }

        if (errors.length() == 0) {
            validationLabel.setText("✅ Tüm alanlar geçerli");
            validationLabel.setStyle("-fx-text-fill: #4CAF50;");
            reserveButton.setDisable(false);
        } else {
            validationLabel.setText(errors.toString().trim());
            validationLabel.setStyle("-fx-text-fill: #FF6B6B;");
            reserveButton.setDisable(true);
        }
    }

    // ----------------- İŞLEMLER -----------------

    private void handleReservation() {
        validateForm();
        if (reserveButton.isDisable()) {
            showAlert(Alert.AlertType.WARNING, "Form Hatası", validationLabel.getText());
            return;
        }

        if (selectedTrip == null) {
            showAlert(Alert.AlertType.WARNING, "Uyarı", "Lütfen bir sefer seçiniz!");
            return;
        }

        int seatNumber = seatSelectionPanel.getSelectedSeatNumber();
        if (seatNumber <= 0) {
            showAlert(Alert.AlertType.WARNING, "Uyarı", "Lütfen bir koltuk seçiniz!");
            return;
        }

        String countryCodeText = countryCodeCombo.getValue(); // "+90 (TR)" gibi
        String countryCode = countryCodeText.substring(1, countryCodeText.indexOf(' ')); // "90"

        String formattedPhone = ValidationUtils.formatPhoneNumber(phoneField.getText(), countryCode);

        Passenger passenger = new Passenger(
                idField.getText(),
                nameField.getText(),
                lastNameField.getText(),
                formattedPhone
        );

        Reservation reservation = reservationService.makeReservation(passenger, selectedTrip, seatNumber);

        if (reservation != null) {
            if (reservation.getStatus() == ReservationStatus.RESERVED) {
                statusLabel.setText("✅ Rezervasyon başarıyla yapıldı!");
                statusLabel.setStyle("-fx-text-fill: #4CAF50; -fx-font-size: 12; -fx-font-weight: bold;");
                showAlert(Alert.AlertType.INFORMATION, "Başarılı",
                        "Rezervasyon başarıyla yapıldı!\nRezervasyon #: " + reservation.getReservationId());
                seatSelectionPanel.updateSeatStatus(seatNumber, ReservationStatus.RESERVED);
            } else {
                statusLabel.setText("⏳ Koltuk dolu, bekleme listesine eklendi!");
                statusLabel.setStyle("-fx-text-fill: #FF9800; -fx-font-size: 12; -fx-font-weight: bold;");
                showAlert(Alert.AlertType.INFORMATION, "Bilgi",
                        "Koltuk dolu. Bekleme listesine eklendi!");
            }

            clearForm();
            refreshReservationLists();
        }
    }

    private void handleCancel() {
        String selected = reservationComboBox.getValue();
        if (selected == null || selected.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Uyarı", "Lütfen iptal etmek için bir rezervasyon seçiniz!");
            return;
        }

        String resId = selected.split(" - ")[0];

        Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmAlert.setTitle("Onay");
        confirmAlert.setContentText("Bu rezervasyonu iptal etmek istediğinizden emin misiniz?");
        Optional<ButtonType> result = confirmAlert.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            boolean success = reservationService.cancelReservation(resId);
            if (success) {
                statusLabel.setText("✅ Rezervasyon iptal edildi!");
                statusLabel.setStyle("-fx-text-fill: #4CAF50; -fx-font-size: 12; -fx-font-weight: bold;");
                showAlert(Alert.AlertType.INFORMATION, "Başarılı", "Rezervasyon iptal edildi.");
                refreshReservationLists();
            } else {
                statusLabel.setText("❌ Hata: Rezervasyon iptal edilemedi!");
                statusLabel.setStyle("-fx-text-fill: #f44336; -fx-font-size: 12; -fx-font-weight: bold;");
                showAlert(Alert.AlertType.ERROR, "Hata", "Rezervasyon iptal edilemedi.");
            }
        }
    }

    private void handleUndo() {
        if (reservationService.getOperationHistorySize() == 0) {
            showAlert(Alert.AlertType.INFORMATION, "Bilgi", "Geri almak için işlem yok.");
            return;
        }

        boolean success = reservationService.undoLastOperation();
        if (success) {
            statusLabel.setText("⟲ Son işlem geri alındı!");
            statusLabel.setStyle("-fx-text-fill: #2196F3; -fx-font-size: 12; -fx-font-weight: bold;");
            showAlert(Alert.AlertType.INFORMATION, "Başarılı", "Son işlem geri alındı.");
            refreshReservationLists();
        }
    }

    // ----------------- YARDIMCI METOTLAR -----------------

    private void clearForm() {
        nameField.clear();
        lastNameField.clear();
        idField.clear();
        phoneField.clear();
        validationLabel.setText("");
        reserveButton.setDisable(true);
    }

    private void refreshReservationLists() {
        if (reservationService == null) return;

        reservationComboBox.getItems().clear();
        StringBuilder resText = new StringBuilder();
        resText.append("═══════════════════════════════════════\n");

        List<Reservation> reservations = reservationService.getAllReservations().stream().toList();
        if (reservations.isEmpty()) {
            resText.append("  Henüz rezervasyon yok.\n");
        } else {
            int count = 1;
            for (Reservation res : reservations) {
                reservationComboBox.getItems().add(
                        res.getReservationId() + " - " +
                                res.getPassenger().getFirstName() + " " + res.getPassenger().getLastName()
                );
                resText.append(String.format(
                        "  %d. %s | Koltuk: %d | ₺%.2f%n",
                        count++,
                        res.getPassenger().getFirstName() + " " + res.getPassenger().getLastName(),
                        res.getSeat().getSeatNumber(),
                        res.getTrip().getPrice()
                ));
            }
        }
        resText.append("═══════════════════════════════════════\n");
        reservationListArea.setText(resText.toString());

        StringBuilder waitText = new StringBuilder();
        waitText.append("╔═════════════════════════════════════╗\n");
        List<Passenger> waitingPassengers = reservationService.getWaitingList();
        if (waitingPassengers.isEmpty()) {
            waitText.append("║  ✅ Bekleme listesi boş              ║\n");
        } else {
            waitText.append("║ ⏳ BEKLEME LİSTESİ                  ║\n");
            waitText.append("╠═════════════════════════════════════╣\n");
            int position = 1;
            for (Passenger p : waitingPassengers) {
                waitText.append(String.format("║ %d. %-31s ║%n",
                        position++,
                        p.getFirstName() + " " + p.getLastName()));
            }
        }
        waitText.append("╚═════════════════════════════════════╝\n");
        waitingListArea.setText(waitText.toString());
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void setSelectedTrip(BusTrip trip) {
        this.selectedTrip = trip;
        statusLabel.setText("✅ Sefer seçildi: " + trip.getTripId());
        statusLabel.setStyle("-fx-text-fill: #2196F3; -fx-font-size: 12; -fx-font-weight: bold;");
        refreshReservationLists();
    }

    public void setReservationService(ReservationService service) {
        this.reservationService = service;
    }
}
