package com.summative;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;

public class hourlyWeatherCardController extends AnchorPane{
    @FXML
    private Label time;

    @FXML
    private Label temperature;

    @FXML
    private Label weather;

    public hourlyWeatherCardController(String t , double temp , String w){
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("hourlyWeatherCard.fxml"));
        fxmlLoader.setRoot(this);
        fxmlLoader.setController(this);

        try {
            fxmlLoader.load();
        } catch (IOException exception) {
            throw new RuntimeException("Error: ", exception);
        }

        //"2026-06-04T00:00"

        time.setText(t);
        temperature.setText(temp + "°");
        weather.setText(w);
    }
}
