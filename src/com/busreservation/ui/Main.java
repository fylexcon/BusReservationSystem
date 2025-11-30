package com.busreservation.ui;

import javafx.application.Application;
import javafx.stage.Stage;
import com.busreservation.utils.Constants;

/**
 * Uygulamanın başlangıç noktası.
 */
public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        primaryStage.setTitle(Constants.WINDOW_TITLE);
        primaryStage.setWidth(Constants.WINDOW_WIDTH);
        primaryStage.setHeight(Constants.WINDOW_HEIGHT);

        // Ana pencereyi oluştur ve göster
        MainWindow mainWindow = new MainWindow(primaryStage);
        primaryStage.setScene(mainWindow.getScene());
        primaryStage.show();

        System.out.println("[SISTEM] Uygulama başlatıldı.");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
