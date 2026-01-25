package rizwankhan.weather_Api.DataTO;

import java.util.List;

public class WheatherResponse {
    private String city;

    private String region;

    private String country;

    private String condition;

    private double temprature;

    public WheatherResponse() {
    }

    public WheatherResponse(String city, String region, String country, String condition, double temprature) {
        this.city = city;
        this.region = region;
        this.country = country;
        this.condition = condition;
        this.temprature = temprature;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public double  getTemprature() {
        return temprature;
    }

    public void setTemprature(double temprature) {
        this.temprature = temprature;
    }

    public WeatherForecast setDayTemp(List<DayTemp> dayList) {
        return null;
    }
}
