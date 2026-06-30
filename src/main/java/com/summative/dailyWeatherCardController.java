package com.summative;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;

public class dailyWeatherCardController extends AnchorPane{
    @FXML
    private Label date;

    @FXML
    private Label temperature;

    @FXML
    private Label weather;

    public dailyWeatherCardController(String d , double maxTemp , double minTemp , String w){
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("dailyWeatherCard.fxml"));
        fxmlLoader.setRoot(this);
        fxmlLoader.setController(this);

        try {
            fxmlLoader.load();
        } catch (IOException exception) {
            throw new RuntimeException("Error: ", exception);
        }

        //"2026-06-04"
        date.setText(d);
        temperature.setText(maxTemp + "°/" + minTemp + "°");
        weather.setText(w);
    }
}

