package com.busreservation.ui;

import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import com.busreservation.service.*;
import java.util.Map;

/**
 * İstatistikler ve raporlama paneli.
 */
public class StatisticsPanel extends VBox {
    private ReservationService reservationService;
    private SeatService seatService;
    private ReportService reportService;
    private CustomerService customerService;

    // İstatistik bileşenleri
    private Label totalReservationsLabel;
    private Label waitingListLabel;
    private Label totalCustomersLabel;
    private Label dailyRevenueLabel;
    private TextArea reportArea;

    public StatisticsPanel(ReservationService reservationService,
                           SeatService seatService,
                           ReportService reportService,
                           CustomerService customerService) {
        this.reservationService = reservationService;
        this.seatService = seatService;
        this.reportService = reportService;
        this.customerService = customerService;

        this.setPadding(new Insets(15));
        this.setSpacing(10);
        this.setStyle("-fx-border-color: #e0e0e0; -fx-border-radius: 10; -fx-border-width: 1;");

        initializeUI();
        refreshStatistics();
    }

    private void initializeUI() {
        // Başlık
        Label titleLabel = new Label("📊 İstatistikler");
        titleLabel.setStyle("-fx-font-size: 16; -fx-font-weight: bold;");

        // İstatistik kartları
        HBox statsBox = new HBox(10);
        statsBox.setPadding(new Insets(10));
        statsBox.setSpacing(10);

        statsBox.getChildren().addAll(
                createStatCard("📦 Toplam Rezervasyon", totalReservationsLabel = new Label("0")),
                createStatCard("⏳ Bekleme Listesi", waitingListLabel = new Label("0")),
                createStatCard("👥 Müşteriler", totalCustomersLabel = new Label("0")),
                createStatCard("💰 Günlük Gelir", dailyRevenueLabel = new Label("₺0"))
        );

        // Rapor butonu
        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(10));

        Button dailyReportBtn = new Button("📅 Günlük Rapor");
        dailyReportBtn.setStyle("-fx-font-size: 12; -fx-padding: 8;");
        dailyReportBtn.setOnAction(e -> showDailyReport());

        Button weeklyReportBtn = new Button("📊 Haftalık Rapor");
        weeklyReportBtn.setStyle("-fx-font-size: 12; -fx-padding: 8;");
        weeklyReportBtn.setOnAction(e -> showWeeklyReport());

        Button frequentCustomersBtn = new Button("⭐ Sık Yolcular");
        frequentCustomersBtn.setStyle("-fx-font-size: 12; -fx-padding: 8;");
        frequentCustomersBtn.setOnAction(e -> showFrequentCustomers());

        buttonBox.getChildren().addAll(dailyReportBtn, weeklyReportBtn, frequentCustomersBtn);

        // Rapor alanı
        Label reportLabel = new Label("Rapor Detayları:");
        reportLabel.setStyle("-fx-font-weight: bold;");
        reportArea = new TextArea();
        reportArea.setPrefHeight(200);
        reportArea.setEditable(false);
        reportArea.setWrapText(true);

        this.getChildren().addAll(
                titleLabel,
                statsBox,
                new Separator(),
                buttonBox,
                reportLabel,
                reportArea
        );
    }

    private VBox createStatCard(String label, Label valueLabel) {
        VBox card = new VBox(5);
        card.setPadding(new Insets(15));
        card.setStyle("-fx-border-color: #4CAF50; -fx-border-radius: 10; -fx-border-width: 2; -fx-background-color: #f1f1f1;");
        card.setAlignment(Pos.CENTER);

        Label titleLabel = new Label(label);
        titleLabel.setStyle("-fx-font-size: 12; -fx-font-weight: bold;");
        valueLabel.setStyle("-fx-font-size: 18; -fx-font-weight: bold; -fx-text-fill: #4CAF50;");

        card.getChildren().addAll(titleLabel, valueLabel);
        return card;
    }

    public void refreshStatistics() {
        if (reservationService != null && seatService != null) {
            totalReservationsLabel.setText(
                    String.valueOf(reservationService.getAllReservations().size())
            );
            waitingListLabel.setText(
                    String.valueOf(reservationService.getWaitingQueueSize())
            );
            totalCustomersLabel.setText(
                    String.valueOf(customerService.getTotalCustomers())
            );

            if (reportService != null) {
                Map<String, Object> dailyReport = reportService.getDailyReport();
                dailyRevenueLabel.setText(
                        "₺" + String.format("%.2f", dailyReport.get("toplam_gelir"))
                );
            }
        }
    }

    private void showDailyReport() {
        Map<String, Object> report = reportService.getDailyReport();
        StringBuilder text = new StringBuilder();
        text.append("📅 GÜNLÜK RAPOR\n");
        text.append("================\n");
        text.append("Tarih: ").append(report.get("tarih")).append("\n");
        text.append("Rezervasyon Sayısı: ").append(report.get("reservasyon_sayısı")).append("\n");
        text.append("Toplam Gelir: ₺").append(String.format("%.2f", report.get("toplam_gelir"))).append("\n");
        text.append("Ortalama Bilet Fiyatı: ₺").append(String.format("%.2f", report.get("ortalama_bilet_fiyatı"))).append("\n");
        reportArea.setText(text.toString());
    }

    private void showWeeklyReport() {
        Map<String, Object> report = reportService.getWeeklyReport();
        StringBuilder text = new StringBuilder();
        text.append("📊 HAFTALIK RAPOR\n");
        text.append("================\n");
        text.append("Dönem: ").append(report.get("dönem")).append("\n");
        text.append("Toplam Rezervasyon: ").append(report.get("reservasyon_sayısı")).append("\n");
        text.append("Toplam Gelir: ₺").append(String.format("%.2f", report.get("toplam_gelir"))).append("\n");
        text.append("Günlük Ortalama: ₺").append(String.format("%.2f", report.get("günlük_ortalama"))).append("\n");
        reportArea.setText(text.toString());
    }

    private void showFrequentCustomers() {
        StringBuilder text = new StringBuilder();
        text.append("⭐ SIK YOLCULAR (5+ Rezervasyon)\n");
        text.append("================================\n");

        var frequentCustomers = customerService.getFrequentCustomers();
        if (frequentCustomers.isEmpty()) {
            text.append("Henüz sık yolcu yok.\n");
        } else {
            for (var customer : frequentCustomers) {
                text.append(String.format("%s | %d rezervasyon%n",
                        customer.toString(),
                        customer.getTotalReservations()
                ));
            }
        }

        reportArea.setText(text.toString());
    }
}
