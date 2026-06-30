package com.summative;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class weatherService {

    private static String location = "Kanata";
    private static double latitude = 45.3001;
    private static double longitude = -75.9161;

    private static weatherData generalWeatherData = new weatherData(null, null, null);

    public static weatherData getGeneralWeatherData(){
        return generalWeatherData;
    }

    public static void setLocation(String l){
        String encodedCityName = URLEncoder.encode(l, StandardCharsets.UTF_8);
        location = encodedCityName;
    }

    public static void refreshWeather(){

        //----------try to get longitude and latitude--------------
        String locationUrl = "https://geocoding-api.open-meteo.com/v1/search?name=" + location +"&count=1&language=en&format=json";

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest locationRequest = HttpRequest.newBuilder()
                .uri(URI.create(locationUrl))
                .GET()
                .build();

        try {
            HttpResponse<String> response = client.send(locationRequest, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                String responseBody = response.body();                
                parseLocationData(responseBody);
            } else {
                System.out.println("error: " + response.statusCode());
            }

        } catch (IOException | InterruptedException e) {
            System.err.println("error: " + e.getMessage());
            return;
        }

        //-------try to get weather---------------
        String weatherUrl = "https://api.open-meteo.com/v1/forecast?latitude=" + latitude +"&longitude="+ longitude +"&daily=weather_code,temperature_2m_max,temperature_2m_min&hourly=temperature_2m,weather_code,apparent_temperature&current=temperature_2m,weather_code,apparent_temperature&timezone=auto";

        HttpRequest weatherRequest = HttpRequest.newBuilder()
                .uri(URI.create(weatherUrl))
                .GET()
                .build();

        try {
            HttpResponse<String> response = client.send(weatherRequest, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                String responseBody = response.body();                
                parseWeatherData(responseBody);
            } else {
                System.out.println("error: " + response.statusCode());
            }

        } catch (IOException | InterruptedException e) {
            System.err.println("error: " + e.getMessage());
        }
    }

    private static void parseLocationData(String jsonString){
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            
            JsonNode rootNode = objectMapper.readTree(jsonString);
            JsonNode resultsNode = rootNode.get("results");

            if (resultsNode != null && resultsNode.isArray() && resultsNode.size() > 0) {
                JsonNode firJsonNode = resultsNode.get(0);
                latitude = firJsonNode.path("latitude").asDouble();
                longitude = firJsonNode.path("longitude").asDouble();
            }

        }catch (Exception e) {
            System.err.println("JSON error: " + e.getMessage());
        }
    }

    private static void parseWeatherData(String jsonString) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            
            JsonNode rootNode = objectMapper.readTree(jsonString);

            JsonNode currentNode = rootNode.get("current");
            JsonNode hourlyNode = rootNode.get("hourly");
            JsonNode dailyNode = rootNode.get("daily");
            

            double currentTemp;
            double currentApparentTemp;
            int weatherCode;
            String currentTime = "";


            weatherInfo currentWeatherInfo = new weatherInfo(0, 0, 0, 0, "");
            if (currentNode != null) {
                currentTemp = currentNode.get("temperature_2m").asDouble();
                currentApparentTemp = currentNode.get("apparent_temperature").asDouble();
                weatherCode = currentNode.get("weather_code").asInt();
                currentTime = currentNode.get("time").asText();
                currentTime = currentTime.substring(0 , 14) + "00";

                currentWeatherInfo = new weatherInfo(currentTemp , currentTemp , currentApparentTemp , weatherCode , currentTime);
            }



            //---------add hourly weatherInfo--------------
            ArrayList<weatherInfo> hourlyForecast = new ArrayList<>();
            if (hourlyNode != null){
                JsonNode timeListNode = hourlyNode.get("time");
                JsonNode tempListNode = hourlyNode.get("temperature_2m");
                JsonNode weatherListNode = hourlyNode.get("weather_code");
                JsonNode apparentTempListNode = hourlyNode.get("apparent_temperature");

                ArrayList<String> hourlytime = objectMapper.convertValue(timeListNode, new TypeReference<ArrayList<String>>() {});
                ArrayList<Double> hourlytemp = objectMapper.convertValue(tempListNode, new TypeReference<ArrayList<Double>>() {});
                ArrayList<Integer> hourlyweather = objectMapper.convertValue(weatherListNode, new TypeReference<ArrayList<Integer>>() {});
                ArrayList<Double> hourlyapparenttemp = objectMapper.convertValue(apparentTempListNode, new TypeReference<ArrayList<Double>>() {});

                int startIndex = hourlytime.indexOf(currentTime);

                for (int i = startIndex ; i < hourlytime.size() ; i++){
                    String time = hourlytime.get(i);
                    double temp = hourlytemp.get(i);
                    double apparentTemp = hourlyapparenttemp.get(i);
                    int weather = hourlyweather.get(i);
                    weatherInfo hourlyWeatherInfo = new weatherInfo(temp, temp, apparentTemp, weather, time);
                    hourlyForecast.add(hourlyWeatherInfo);
                    if (hourlyForecast.size() == 24){
                        break;
                    }
                }
            }

            //---------add daily weatherInfo--------------
            ArrayList<weatherInfo> dailyForecast = new ArrayList<>();
            if (dailyNode != null){
                JsonNode timeListNode = dailyNode.get("time");
                JsonNode maxTempListNode = dailyNode.get("temperature_2m_max");
                JsonNode minTempListNode = dailyNode.get("temperature_2m_min");
                JsonNode weatherListNode = dailyNode.get("weather_code");

                ArrayList<String> dailytime = objectMapper.convertValue(timeListNode, new TypeReference<ArrayList<String>>() {});
                ArrayList<Double> dailymaxtemp = objectMapper.convertValue(maxTempListNode, new TypeReference<ArrayList<Double>>() {});
                ArrayList<Double> dailymintemp = objectMapper.convertValue(minTempListNode, new TypeReference<ArrayList<Double>>() {});
                ArrayList<Integer> dailyweather = objectMapper.convertValue(weatherListNode, new TypeReference<ArrayList<Integer>>() {});


                for (int i = 0 ; i < dailytime.size() ; i++){
                    String time = dailytime.get(i);
                    double maxTemp = dailymaxtemp.get(i);
                    double minTemp = dailymintemp.get(i);
                    int weather = dailyweather.get(i);
                    weatherInfo dailyWeatherInfo = new weatherInfo(maxTemp, minTemp, maxTemp, weather, time);
                    dailyForecast.add(dailyWeatherInfo);
                }
            }


            // -------------weather DAta!!-------
            generalWeatherData = new weatherData(currentWeatherInfo, hourlyForecast, dailyForecast);

        } catch (Exception e) {
            System.err.println("JSON error: " + e.getMessage());
        }
    }
}