package com.busreservation.ui;

import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import com.busreservation.service.SearchService;
import com.busreservation.model.*;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Consumer;

/**
 * Gelişmiş sefer arama paneli.
 * Sonuçlardan sefer seçilip rezervasyon sekmesine yönlenebilir.
 */
public class SearchPanel extends VBox {

    private SearchService searchService;

    private TextField startCityField;
    private TextField endCityField;
    private DatePicker datePicker;
    private Spinner<Double> minPriceSpinner;
    private Spinner<Double> maxPriceSpinner;
    private ComboBox<String> sortComboBox;
    private TextArea resultsArea;
    private Label resultCountLabel;
    private ListView<BusTrip> resultsListView;

    private Consumer<BusTrip> onTripSelectedFromResults;

    public SearchPanel(SearchService searchService) {
        this.searchService = searchService;
        this.setPadding(new Insets(15));
        this.setSpacing(10);
        this.setStyle("-fx-border-color: #e0e0e0; -fx-border-radius: 10; -fx-border-width: 1;");
        initializeUI();
    }

    private void initializeUI() {
        Label titleLabel = new Label("🔍 Sefer Arama");
        titleLabel.setStyle("-fx-font-size: 16; -fx-font-weight: bold;");

        VBox searchCriteria = new VBox(10);
        searchCriteria.setPadding(new Insets(15));
        searchCriteria.setStyle("-fx-background-color: #f0f0f0; -fx-border-radius: 10;");

        HBox startCityBox = createLabeledField("📍 Başlangıç Şehri:",
                startCityField = new TextField());
        startCityField.setPromptText("İstanbul");

        HBox endCityBox = createLabeledField("🎯 Varış Şehri:",
                endCityField = new TextField());
        endCityField.setPromptText("Ankara");

        HBox dateBox = createLabeledField("📅 Tarih:",
                datePicker = new DatePicker());
        datePicker.setValue(LocalDate.of(2025, 12, 5));

        HBox priceBox = new HBox(10);
        priceBox.setPadding(new Insets(8));
        Label priceLabel = new Label("💰 Fiyat Aralığı (₺):");
        priceLabel.setPrefWidth(140);
        priceLabel.setStyle("-fx-font-weight: bold;");
        minPriceSpinner = new Spinner<>(0.0, 10000.0, 0.0, 50.0);
        minPriceSpinner.setPrefWidth(90);
        maxPriceSpinner = new Spinner<>(0.0, 10000.0, 10000.0, 50.0);
        maxPriceSpinner.setPrefWidth(90);
        Label dash = new Label("–");
        dash.setStyle("-fx-font-size: 14; -fx-font-weight: bold;");
        priceBox.getChildren().addAll(priceLabel, minPriceSpinner, dash, maxPriceSpinner);

        HBox sortBox = createLabeledField("📊 Sıralama:", sortComboBox = new ComboBox<>());
        sortComboBox.getItems().addAll(
                "Varsayılan",
                "💰 Fiyata Göre (Düşük-Yüksek)",
                "🕐 Saate Göre (Erken-Geç)",
                "🪑 Boş Koltuk Sayısı"
        );
        sortComboBox.setValue("Varsayılan");

        Button searchButton = new Button("🔍 SEFERLERİ ARA");
        searchButton.setPrefWidth(300);
        searchButton.setPrefHeight(40);
        searchButton.setStyle(
                "-fx-font-size: 13; " +
                        "-fx-padding: 12; " +
                        "-fx-background-color: #2196F3; " +
                        "-fx-text-fill: white; " +
                        "-fx-font-weight: bold; " +
                        "-fx-border-radius: 8;"
        );
        searchButton.setOnAction(e -> performSearch());

        HBox searchButtonBox = new HBox(searchButton);
        searchButtonBox.setAlignment(Pos.CENTER);

        searchCriteria.getChildren().addAll(
                titleLabel,
                startCityBox,
                endCityBox,
                dateBox,
                priceBox,
                sortBox,
                searchButtonBox
        );

        Label resultsLabel = new Label("📋 Arama Sonuçları");
        resultsLabel.setStyle("-fx-font-size: 14; -fx-font-weight: bold;");

        resultCountLabel = new Label("Sefer sayısı: 0");
        resultCountLabel.setStyle("-fx-font-size: 11; -fx-text-fill: #666666;");

        resultsArea = new TextArea();
        resultsArea.setPrefHeight(180);
        resultsArea.setEditable(false);
        resultsArea.setWrapText(true);
        resultsArea.setStyle(
                "-fx-control-inner-background: #ffffff; " +
                        "-fx-text-fill: #000000; " +
                        "-fx-font-family: 'Courier New'; " +
                        "-fx-font-size: 10; " +
                        "-fx-padding: 10;"
        );

        resultsListView = new ListView<>();
        resultsListView.setPrefHeight(160);
        resultsListView.setCellFactory(param -> new ListCell<BusTrip>() {
            @Override
            protected void updateItem(BusTrip trip, boolean empty) {
                super.updateItem(trip, empty);
                if (empty || trip == null) {
                    setText(null);
                } else {
                    setText(trip.getTripId() + " | " +
                            trip.getStartCity() + " → " + trip.getEndCity() + " | " +
                            trip.getDepartureTime().toLocalTime() + " | ₺" + trip.getPrice());
                }
            }
        });

        resultsListView.getSelectionModel().selectedItemProperty().addListener((obs, o, n) -> {
            if (n != null && onTripSelectedFromResults != null) {
                onTripSelectedFromResults.accept(n);
            }
        });

        VBox resultsSection = new VBox(8);
        resultsSection.setPadding(new Insets(15));
        resultsSection.setStyle("-fx-background-color: #ffffff; -fx-border-radius: 10; -fx-border-color: #e0e0e0; -fx-border-width: 1;");
        resultsSection.getChildren().addAll(
                resultsLabel,
                resultCountLabel,
                resultsArea,
                new Label("✨ Sonuçlardan sefer seçin ve Rezervasyon sekmesine geçin:"),
                resultsListView
        );

        ScrollPane scrollPane = new ScrollPane(new VBox(10,
                searchCriteria,
                new Separator(),
                resultsSection
        ));
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");

        this.getChildren().add(scrollPane);
    }

    private HBox createLabeledField(String label, Control control) {
        HBox box = new HBox(10);
        box.setPadding(new Insets(8));
        Label lbl = new Label(label);
        lbl.setPrefWidth(140);
        lbl.setStyle("-fx-font-weight: bold;");
        control.setPrefWidth(220);
        box.getChildren().addAll(lbl, control);
        return box;
    }

    private void performSearch() {
        TripSearchCriteria criteria = new TripSearchCriteria(
                startCityField.getText().isEmpty() ? null : startCityField.getText(),
                endCityField.getText().isEmpty() ? null : endCityField.getText(),
                datePicker.getValue(),
                minPriceSpinner.getValue(),
                maxPriceSpinner.getValue()
        );

        List<BusTrip> results = searchService.searchTrips(criteria);

        String sortOption = sortComboBox.getValue();
        switch (sortOption) {
            case "💰 Fiyata Göre (Düşük-Yüksek)":
                results = searchService.sortByPrice(results);
                break;
            case "🕐 Saate Göre (Erken-Geç)":
                results = searchService.sortByDepartureTime(results);
                break;
            case "🪑 Boş Koltuk Sayısı":
                results = searchService.sortByAvailability(results);
                break;
        }

        displayResults(results);
    }

    private void displayResults(List<BusTrip> results) {
        StringBuilder resultText = new StringBuilder();

        if (results.isEmpty()) {
            resultText.append("❌ Maalesef, arama kriterlerinize uygun sefer bulunamadı.\n");
            resultText.append("\n💡 İpuçları:\n");
            resultText.append("  • Farklı şehirler deneyin\n");
            resultText.append("  • Tarih aralığını genişletin\n");
            resultText.append("  • Fiyat filtresini ayarlayın\n");
            resultCountLabel.setText("Sefer sayısı: 0");
        } else {
            resultText.append("✅ ").append(results.size()).append(" SEFER BULUNDU\n");
            resultText.append("═".repeat(90)).append("\n\n");

            int count = 1;
            for (BusTrip trip : results) {
                String startTime = trip.getDepartureTime().toLocalTime().toString();
                String endTime = trip.getArrivalTime().toLocalTime().toString();
                int duration = (int) trip.getDepartureTime().until(trip.getArrivalTime(),
                        java.time.temporal.ChronoUnit.HOURS);

                resultText.append(String.format(
                        "%d. %-6s │ %s → %s │ %s – %s (%dh) │ ₺%.2f%n",
                        count++,
                        trip.getTripId(),
                        String.format("%-10s", trip.getStartCity()),
                        String.format("%-10s", trip.getEndCity()),
                        startTime,
                        endTime,
                        duration,
                        trip.getPrice()
                ));
            }

            resultText.append("\n").append("═".repeat(90)).append("\n");
            resultCountLabel.setText("Sefer sayısı: " + results.size());
        }

        resultsArea.setText(resultText.toString());
        resultsListView.getItems().setAll(results);
    }

    public void setOnTripSelectedFromResults(Consumer<BusTrip> callback) {
        this.onTripSelectedFromResults = callback;
    }
}
