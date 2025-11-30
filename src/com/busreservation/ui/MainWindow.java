package com.busreservation.ui;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import com.busreservation.service.BusTripService;
import com.busreservation.service.SeatService;
import com.busreservation.service.ReservationService;
import com.busreservation.model.BusTrip;
import java.time.LocalDateTime;

/**
 * Ana pencere sınıfı.
 * Sol taraf: Sefer seçimi
 * Orta: Koltuk seçimi
 * Sağ taraf: Rezervasyon formu ve bekleme listesi
 * Alt taraf: Çıkış butonu
 */
public class MainWindow {
    private Scene scene;
    private BusTripService busTripService;
    private SeatService seatService;
    private ReservationService reservationService;

    // UI Bileşenleri
    private TripSelectionPanel tripSelectionPanel;
    private SeatSelectionPanel seatSelectionPanel;
    private ReservationPanel reservationPanel;
    private Stage stage;

    public MainWindow(Stage primaryStage) {
        this.stage = primaryStage;

        // Pencere kapanırken veriyi kaydet
        stage.setOnCloseRequest(event -> saveDataOnExit());

        // Servisleri başlat
        this.busTripService = new BusTripService();
        this.reservationService = new ReservationService(null);

        // Test verileri ekle
        initializeSampleData();

        // UI'ı oluştur
        this.scene = createScene();
    }

    /**
     * Test verileri (3 sefer) ekle.
     */
    private void initializeSampleData() {
        BusTrip trip1 = new BusTrip(
                "TR001", "İstanbul", "Ankara",
                LocalDateTime.of(2025, 12, 1, 9, 0),
                LocalDateTime.of(2025, 12, 1, 15, 0),
                40, 150.0
        );

        BusTrip trip2 = new BusTrip(
                "TR002", "Ankara", "İzmir",
                LocalDateTime.of(2025, 12, 1, 10, 30),
                LocalDateTime.of(2025, 12, 1, 17, 30),
                40, 180.0
        );

        BusTrip trip3 = new BusTrip(
                "TR003", "İzmir", "Antalya",
                LocalDateTime.of(2025, 12, 1, 11, 0),
                LocalDateTime.of(2025, 12, 1, 18, 0),
                40, 200.0
        );

        busTripService.addTrip(trip1);
        busTripService.addTrip(trip2);
        busTripService.addTrip(trip3);
    }

    /**
     * Ana scene'i oluştur.
     */
    private Scene createScene() {
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(10));

        // Sol Panel: Sefer Seçimi
        tripSelectionPanel = new TripSelectionPanel(busTripService);
        tripSelectionPanel.setPrefWidth(250);

        // Orta Panel: Koltuk Seçimi
        seatSelectionPanel = new SeatSelectionPanel();
        seatSelectionPanel.setPrefWidth(500);

        // Sağ Panel: Rezervasyon Formu
        reservationPanel = new ReservationPanel(reservationService, seatSelectionPanel);
        reservationPanel.setPrefWidth(300);

        // Sefer seçildiğinde koltukları göster
        tripSelectionPanel.setOnTripSelected((trip) -> {
            seatService = new SeatService(40);
            reservationService = new ReservationService(seatService);
            reservationPanel.setReservationService(reservationService);
            seatSelectionPanel.displaySeats(seatService.getAllSeats());
            reservationPanel.setSelectedTrip(trip);
        });

        // Layout
        HBox mainLayout = new HBox(10);
        mainLayout.getChildren().addAll(
                tripSelectionPanel,
                seatSelectionPanel,
                reservationPanel
        );

        // Alt: Çıkış Butonu
        Button exitButton = new Button("Çıkış");
        exitButton.setPrefWidth(100);
        exitButton.setStyle("-fx-font-size: 12; -fx-padding: 8;");
        exitButton.setOnAction(event -> {
            saveDataOnExit();
            stage.close();
        });

        HBox bottomBox = new HBox();
        bottomBox.setAlignment(Pos.CENTER);
        bottomBox.setPadding(new Insets(10));
        bottomBox.getChildren().add(exitButton);

        root.setCenter(mainLayout);
        root.setBottom(bottomBox);

        Scene scene = new Scene(root, 1200, 850);
        return scene;
    }

    /**
     * Çıkışta veri kaydet.
     */
    private void saveDataOnExit() {
        if (reservationService != null) {
            reservationService.saveReservations();
            System.out.println("[SISTEM] Veri kaydedilip uygulama kapatılıyor...");
        }
    }

    public Scene getScene() {
        return scene;
    }
}
