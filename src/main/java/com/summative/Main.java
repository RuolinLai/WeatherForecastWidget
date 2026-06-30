package com.summative;

import java.time.LocalTime;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        petStage pStage = new petStage();
        pStage.show();

        FXMLLoader petLoader = new FXMLLoader(getClass().getResource("/com/summative/pet.fxml"));
        petLoader.load();
        petController petC = petLoader.getController();
        FXMLLoader weatherForecastLoader = new FXMLLoader(getClass().getResource("/com/summative/weather_forecast.fxml"));
        weatherForecastLoader.load();
        weatherForecastController weatherC = weatherForecastLoader.getController();

        Timeline timeline = new Timeline(
                    new KeyFrame(Duration.seconds(1), event -> {
                        LocalTime now = LocalTime.now();
                        int minute = now.getMinute();
                        int second = now.getSecond();

                        if ((minute == 0 || minute == 30) && second == 0) {
                            petC.refreshPet();
                            weatherC.refreshWeatherForecast();
                        }
                    })
                );

                timeline.setCycleCount(Animation.INDEFINITE);
                timeline.play();

    }

    public static void main(String[] args) {

        launch(args);
    }
}