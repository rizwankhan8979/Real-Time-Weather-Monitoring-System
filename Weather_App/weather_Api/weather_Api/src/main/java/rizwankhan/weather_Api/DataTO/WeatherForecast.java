package rizwankhan.weather_Api.DataTO;
import java.util.List;

public class WeatherForecast {
    private WheatherResponse response;
    private List<DayTemp> dayTemp;

    public WheatherResponse getResponse() {
        return response;
    }

    public void setResponse(WheatherResponse response) {
        this.response = response;
    }

    public List<DayTemp> getDayTemp() {
        return dayTemp;
    }

    public void setDayTemp(List<DayTemp> dayTemp) {
        this.dayTemp = dayTemp;
    }
}
