package com.summative;
import java.io.IOException;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class weatherForecastStage extends Stage{

    private weatherForecastController controller;

    public weatherForecastStage(){
        try{
            FXMLLoader loader = new FXMLLoader(getClass().getResource("weather_forecast.fxml"));
            Parent root = loader.load();
            
            this.controller = loader.getController();

            Scene scene = new Scene(root);
            this.initStyle(StageStyle.TRANSPARENT); //make the title bar disappear
            scene.setFill(Color.TRANSPARENT);
            this.setAlwaysOnTop(true);
            this.setResizable(false);
            this.setScene(scene);

        }
        catch(IOException e){
            System.out.println("ERROR: " + e);
        }
    }

    public void refreshUI() {
        if (controller != null) {
            controller.refreshWeatherForecast();
        }
    }
}
