package com.busreservation.ui;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.Priority;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import com.busreservation.service.*;
import com.busreservation.model.BusTrip;
import com.busreservation.utils.ThemeManager;
import java.time.LocalDateTime;

/**
 * Ana pencere - Tab yapısı + Sefer arama entegrasyonu.
 */
public class MainWindow {
    private Scene scene;
    private BusTripService busTripService;
    private SeatService seatService;
    private ReservationService reservationService;
    private SearchService searchService;
    private CustomerService customerService;
    private ReportService reportService;
    private Stage stage;

    // UI Bileşenleri
    private TabPane tabPane;
    private TripSelectionPanel tripSelectionPanel;
    private SeatSelectionPanel seatSelectionPanel;
    private ReservationPanel reservationPanel;
    private SearchPanel searchPanel;

    public MainWindow(Stage primaryStage) {
        this.stage = primaryStage;
        stage.setOnCloseRequest(event -> saveDataOnExit());

        // Servisleri başlat
        this.busTripService = new BusTripService();
        this.customerService = new CustomerService();
        initializeSampleData();

        this.scene = createScene();
        ThemeManager.applyTheme(scene);
    }

    private void initializeSampleData() {
        // 15 örnek sefer
        BusTrip trip1 = new BusTrip("TR001", "İstanbul", "Ankara",
                LocalDateTime.of(2025, 12, 5, 9, 0),
                LocalDateTime.of(2025, 12, 5, 15, 0), 40, 150.0);
        BusTrip trip2 = new BusTrip("TR002", "Ankara", "İzmir",
                LocalDateTime.of(2025, 12, 5, 10, 30),
                LocalDateTime.of(2025, 12, 5, 17, 30), 40, 180.0);
        BusTrip trip3 = new BusTrip("TR003", "İzmir", "Antalya",
                LocalDateTime.of(2025, 12, 5, 11, 0),
                LocalDateTime.of(2025, 12, 5, 18, 0), 40, 200.0);
        BusTrip trip4 = new BusTrip("TR004", "İstanbul", "İzmir",
                LocalDateTime.of(2025, 12, 5, 12, 0),
                LocalDateTime.of(2025, 12, 5, 20, 0), 40, 250.0);
        BusTrip trip5 = new BusTrip("TR005", "Ankara", "Gaziantep",
                LocalDateTime.of(2025, 12, 5, 14, 0),
                LocalDateTime.of(2025, 12, 5, 20, 0), 40, 120.0);
        BusTrip trip6 = new BusTrip("TR006", "İstanbul", "Ankara",
                LocalDateTime.of(2025, 12, 5, 6, 0),
                LocalDateTime.of(2025, 12, 5, 12, 0), 40, 130.0);
        BusTrip trip7 = new BusTrip("TR007", "İzmir", "Ankara",
                LocalDateTime.of(2025, 12, 5, 16, 30),
                LocalDateTime.of(2025, 12, 5, 22, 30), 40, 160.0);
        BusTrip trip8 = new BusTrip("TR008", "Ankara", "Adana",
                LocalDateTime.of(2025, 12, 5, 8, 0),
                LocalDateTime.of(2025, 12, 5, 14, 0), 40, 140.0);
        BusTrip trip9 = new BusTrip("TR009", "Bursa", "İstanbul",
                LocalDateTime.of(2025, 12, 5, 7, 30),
                LocalDateTime.of(2025, 12, 5, 10, 30), 40, 90.0);
        BusTrip trip10 = new BusTrip("TR010", "İstanbul", "Bursa",
                LocalDateTime.of(2025, 12, 5, 13, 0),
                LocalDateTime.of(2025, 12, 5, 16, 0), 40, 95.0);
        BusTrip trip11 = new BusTrip("TR011", "Ankara", "Konya",
                LocalDateTime.of(2025, 12, 5, 11, 0),
                LocalDateTime.of(2025, 12, 5, 14, 30), 40, 100.0);
        BusTrip trip12 = new BusTrip("TR012", "Konya", "Ankara",
                LocalDateTime.of(2025, 12, 5, 15, 0),
                LocalDateTime.of(2025, 12, 5, 18, 30), 40, 105.0);
        BusTrip trip13 = new BusTrip("TR013", "İzmir", "İstanbul",
                LocalDateTime.of(2025, 12, 5, 20, 0),
                LocalDateTime.of(2025, 12, 6, 4, 0), 40, 220.0);
        BusTrip trip14 = new BusTrip("TR014", "Antalya", "İstanbul",
                LocalDateTime.of(2025, 12, 5, 19, 0),
                LocalDateTime.of(2025, 12, 6, 5, 0), 40, 280.0);
        BusTrip trip15 = new BusTrip("TR015", "Adana", "İzmir",
                LocalDateTime.of(2025, 12, 5, 17, 0),
                LocalDateTime.of(2025, 12, 6, 2, 0), 40, 270.0);

        busTripService.addTrip(trip1);
        busTripService.addTrip(trip2);
        busTripService.addTrip(trip3);
        busTripService.addTrip(trip4);
        busTripService.addTrip(trip5);
        busTripService.addTrip(trip6);
        busTripService.addTrip(trip7);
        busTripService.addTrip(trip8);
        busTripService.addTrip(trip9);
        busTripService.addTrip(trip10);
        busTripService.addTrip(trip11);
        busTripService.addTrip(trip12);
        busTripService.addTrip(trip13);
        busTripService.addTrip(trip14);
        busTripService.addTrip(trip15);
    }

    private Scene createScene() {
        BorderPane root = new BorderPane();

        HBox topBar = createTopBar();
        root.setTop(topBar);

        tabPane = new TabPane();
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);

        Tab reservationTab = createReservationTab();
        tabPane.getTabs().add(reservationTab);

        Tab searchTab = createSearchTab();
        tabPane.getTabs().add(searchTab);

        root.setCenter(tabPane);

        HBox bottomBar = createBottomBar();
        root.setBottom(bottomBar);

        scene = new Scene(root, 1400, 900);
        return scene;
    }

    private HBox createTopBar() {
        HBox topBar = new HBox();
        topBar.setPadding(new Insets(15));
        topBar.setStyle("-fx-background-color: #2c3e50;");
        topBar.setSpacing(20);
        topBar.setAlignment(Pos.CENTER_LEFT);

        Label titleLabel = new Label("🚌 Otobüs Bileti Rezervasyon Sistemi v3.0");
        titleLabel.setStyle("-fx-font-size: 18; -fx-font-weight: bold; -fx-text-fill: white;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button themeToggleBtn = new Button("🌙 Tema Değiştir");
        themeToggleBtn.setStyle("-fx-font-size: 12; -fx-padding: 8;");
        themeToggleBtn.setOnAction(e -> ThemeManager.toggleTheme(scene));

        topBar.getChildren().addAll(titleLabel, spacer, themeToggleBtn);
        return topBar;
    }

    private Tab createReservationTab() {
        Tab tab = new Tab("🎫 Rezervasyon", new Label());
        tab.setClosable(false);

        HBox tabContent = new HBox(15);
        tabContent.setPadding(new Insets(15));

        seatService = new SeatService(40);
        reservationService = new ReservationService(seatService);
        reportService = new ReportService(reservationService);

        tripSelectionPanel = new TripSelectionPanel(busTripService, seatService);
        tripSelectionPanel.setPrefWidth(300);

        seatSelectionPanel = new SeatSelectionPanel();
        seatSelectionPanel.setPrefWidth(500);

        reservationPanel = new ReservationPanel(reservationService, seatSelectionPanel);
        reservationPanel.setPrefWidth(350);

        tripSelectionPanel.setOnTripSelected(trip -> {
            seatService = new SeatService(40);
            reservationService = new ReservationService(seatService);
            reportService = new ReportService(reservationService);

            tripSelectionPanel = new TripSelectionPanel(busTripService, seatService);
            tripSelectionPanel.setPrefWidth(300);

            seatSelectionPanel = new SeatSelectionPanel(); // We will fix this class next
            seatSelectionPanel.setPrefWidth(500);

            reservationPanel = new ReservationPanel(reservationService, seatSelectionPanel);
            reservationPanel.setPrefWidth(350);
        });


        tabContent.getChildren().addAll(tripSelectionPanel, seatSelectionPanel, reservationPanel);
        tab.setContent(tabContent);
        ScrollPane mainScroll = new ScrollPane(tabContent);
        mainScroll.setFitToHeight(true); // Content matches height
        mainScroll.setFitToWidth(true);  // Content matches width (prevents horizontal scroll if possible)
        mainScroll.setPannable(true);    // Allows drag-scrolling

        // Set the ScrollPane as the tab content, NOT the HBox directly
        tab.setContent(mainScroll);
        return tab;
    }

    private Tab createSearchTab() {
        Tab tab = new Tab("🔍 Sefer Ara", new Label());
        tab.setClosable(false);

        searchService = new SearchService(busTripService, seatService);
        searchPanel = new SearchPanel(searchService);

        // Arama sonuçlarından sefer seçildiğinde rezervasyon sekmesine geç
        searchPanel.setOnTripSelectedFromResults(trip -> {
            tabPane.getSelectionModel().select(0); // Rezervasyon tab
            tripSelectionPanel.selectTrip(trip);
            reservationPanel.setSelectedTrip(trip);
        });

        tab.setContent(searchPanel);
        return tab;
    }

    private HBox createBottomBar() {
        HBox bottomBar = new HBox();
        bottomBar.setPadding(new Insets(15));
        bottomBar.setAlignment(Pos.CENTER);
        bottomBar.setStyle("-fx-background-color: #ecf0f1;");

        Button exitButton = new Button("❌ Çıkış");
        exitButton.setPrefWidth(150);
        exitButton.setStyle("-fx-font-size: 13; -fx-padding: 10;");
        exitButton.setOnAction(event -> {
            saveDataOnExit();
            stage.close();
        });

        bottomBar.getChildren().add(exitButton);
        return bottomBar;
    }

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
