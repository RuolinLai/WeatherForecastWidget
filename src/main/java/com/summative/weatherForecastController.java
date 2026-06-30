package com.summative;

import java.util.ArrayList;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class weatherForecastController {
    @FXML
    private ImageView close_button;

    @FXML
    private AnchorPane rootPane;

    @FXML
    private ScrollPane scrollPane;
    
    @FXML
    private Label mainTemp;

    @FXML
    private Label apparentTemp;

    @FXML
    private ImageView background;

    @FXML
    private HBox hourlyWeatherContainer;

    @FXML
    private VBox dailyWeatherContainer;

    private double deltaX;
    private double deltaY;

    @FXML
    public void initialize() {
        rootPane_setupDrag(); 
        scrollPane_setupDrag();
        refreshWeatherForecast();
    }

    public void refreshWeatherForecast(){
        weatherService.refreshWeather();
        weatherData wData = weatherService.getGeneralWeatherData();
        weatherInfo currentWeatherInfo = wData.getCurrent();
        ArrayList<weatherInfo> hourlyWeatherArrayList = wData.getHourlyForecast();
        ArrayList<weatherInfo> dailyWeatherArrayList = wData.getDailyForecast();
        
        // ---------------set current weather and gif -----------------
        mainTemp.setText(currentWeatherInfo.getMaxTemperature() + "°C");
        apparentTemp.setText("feel like " + currentWeatherInfo.getApparentTemperature() + "°C");


        int currentWeatherCode = currentWeatherInfo.getWeather();
        String currentWeatherType = tool.determineWeather(currentWeatherCode);
        String imagePath = getClass().getResource("/com/summative/" + currentWeatherType +"_bg.gif").toExternalForm();
        Image newImage = new Image(imagePath);
        background.setImage(newImage);


        // --------------set hourly weather ---------------
        hourlyWeatherContainer.getChildren().clear();
        for (int i = 0 ; i < hourlyWeatherArrayList.size() ; i++){
            weatherInfo hourlyWeatherInfo = hourlyWeatherArrayList.get(i);
            double hourlyTemperature = hourlyWeatherInfo.getMaxTemperature();

            String hourlyTime = hourlyWeatherInfo.getTime();
            String date = tool.getDate(hourlyTime , true);
            String hour = tool.getHour(hourlyTime);
            hourlyTime = date + " " + hour;

            int hourlyWeatherCode = hourlyWeatherInfo.getWeather();
            String hourlyWeatherType = tool.determineWeather(hourlyWeatherCode);

            hourlyWeatherCardController card = new hourlyWeatherCardController(hourlyTime, hourlyTemperature, hourlyWeatherType);
            hourlyWeatherContainer.getChildren().add(card);
        }

        //-------------set daily weather--------------
        dailyWeatherContainer.getChildren().clear();
        for (int i = 0 ; i < dailyWeatherArrayList.size() ; i++){
            weatherInfo dailyWeatherInfo = dailyWeatherArrayList.get(i);
            double dailyMaxTemperature = dailyWeatherInfo.getMaxTemperature();
            double dailyMinTemperature = dailyWeatherInfo.getMinTemperature();

            String date = dailyWeatherInfo.getTime();
            date = tool.getDate(date, false);

            int dailyWeatherCode = dailyWeatherInfo.getWeather();
            String dailyWeatherType = tool.determineWeather(dailyWeatherCode);
            dailyWeatherCardController card = new dailyWeatherCardController(date, dailyMaxTemperature, dailyMinTemperature , dailyWeatherType);
            dailyWeatherContainer.getChildren().add(card);
        }

    }

    public void close() {
        Stage stage = (Stage) close_button.getScene().getWindow();
        stage.close();
    }

    private void rootPane_setupDrag() {
        rootPane.setOnMousePressed(e -> {
            deltaX = e.getSceneX();
            deltaY = e.getSceneY();
        });
        rootPane.setOnMouseDragged(e -> {
            Stage stage = (Stage) rootPane.getScene().getWindow();
            stage.setX(e.getScreenX() - deltaX);
            stage.setY(e.getScreenY() - deltaY);
        });
    }

    private void scrollPane_setupDrag() {
        scrollPane.addEventFilter(javafx.scene.input.MouseEvent.MOUSE_PRESSED, e -> {
            deltaX = e.getSceneX();
            deltaY = e.getSceneY();
        });
        scrollPane.addEventFilter(javafx.scene.input.MouseEvent.MOUSE_DRAGGED, e -> {
            Stage stage = (Stage) scrollPane.getScene().getWindow();
            stage.setX(e.getScreenX() - deltaX);
            stage.setY(e.getScreenY() - deltaY);
        });
    }
}
