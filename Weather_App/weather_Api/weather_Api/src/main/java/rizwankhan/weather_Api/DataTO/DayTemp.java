package rizwankhan.weather_Api.DataTO;

import java.time.LocalDate;

public class DayTemp {
    private String date;
    private double mintemp;
    private double maxtemp;
    private double avgtemp;

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public double getMintemp() {
        return mintemp;
    }

    public void setMintemp(double mintemp) {
        this.mintemp = mintemp;
    }

    public double getMaxtemp() {
        return maxtemp;
    }

    public void setMaxtemp(double maxtemp) {
        this.maxtemp = maxtemp;
    }

    public double getAvgtemp() {
        return avgtemp;
    }

    public void setAvgtemp(double avgtemp) {
        this.avgtemp = avgtemp;
    }
}
