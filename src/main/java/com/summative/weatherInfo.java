package com.summative;

public class weatherInfo {
    private double maxTemperature;
    private double minTemperature;
    private double apparentTemperature;
    private int weather;
    private String time;


    public weatherInfo(double max_tem, double min_tem , double ap_tem, int w ,String t){
        maxTemperature = max_tem;
        minTemperature = min_tem;
        apparentTemperature = ap_tem;
        weather = w;
        time = t;
    }

    public double getMaxTemperature() { return maxTemperature; }
    public double getMinTemperature() { return minTemperature; }
    public double getApparentTemperature(){return apparentTemperature;}
    public int getWeather() { return weather; }
    public String getTime() { return time; }

    @Override
    public String toString() {
        return "weatherInfo{" +
                "maxTemperature=" + maxTemperature +
                ", minTemperature=" + minTemperature +
                ", apparentTemperature=" + apparentTemperature +
                ", weather=" + weather +
                ", time='" + time + '\'' +
                '}';
    }
}
