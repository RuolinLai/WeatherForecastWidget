package com.summative;

import java.util.ArrayList;

public class weatherData {
    private weatherInfo current;
    private ArrayList<weatherInfo> hourlyForecast;
    private ArrayList<weatherInfo> dailyForecast;

    public weatherData(weatherInfo c , ArrayList<weatherInfo> hourly, ArrayList<weatherInfo> daily) {
        current = c;
        hourlyForecast = hourly;
        dailyForecast = daily;
    }

    public weatherInfo getCurrent() {
        return current;
    }

    public ArrayList<weatherInfo> getHourlyForecast() {
        return hourlyForecast;
    }

    public ArrayList<weatherInfo> getDailyForecast() {
        return dailyForecast;
    }

    @Override
    public String toString() {
        return "weatherData{" +
                "current=" + current +
                ", hourlyForecast=" + hourlyForecast +
                ", dailyForecast=" + dailyForecast +
                '}';
    }
}