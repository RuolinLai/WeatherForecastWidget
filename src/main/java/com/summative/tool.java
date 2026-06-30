package com.summative;

public class tool {
    public static String determineWeather(int weatherCode){
        if (weatherCode <= 1) {
            return "sunny";
        } 
        else if (weatherCode <= 49) {
            return "cloudy";
        } 
        else if ((weatherCode >= 50 && weatherCode <= 69) || (weatherCode >= 80 && weatherCode <= 84) || weatherCode >= 95) {
            return "rainy"; 
        } 
        else {
            return "snowy";
        }
    }

    public static String getDate(String time , boolean isForHourCard){
        //"2026-06-04T00:00"
        int index;
        if (isForHourCard){
            index = 10;
        }
        else{
            index = time.length();
        }
        String date = time.substring(5 , index);
        String[] dateArray = date.split("-");
        String month = dateArray[0];
        String day = dateArray[1];
        if (month.charAt(0) == '0'){
            month = String.valueOf(month.charAt(1));
        }
        if (day.charAt(0) == '0'){
            day = String.valueOf(day.charAt(1));
        }
        date = month + "/" + day;
        return date;
    }

    public static String getHour(String time){
        //"2026-06-04T00:00"
        String hour = time.substring(11);
        return hour;
    }
}
