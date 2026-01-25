package rizwankhan.weather_Api.Service;
import org.springframework.web.client.RestTemplate;
import rizwankhan.weather_Api.DataTO.*;
import java.util.ArrayList;
import java.util.List;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class WeatherService {
    @Value("${weather.api.key}")
    private String apikey;

    @Value("${weather.api.url}")
    private String apiUrl;

    public String Test(){
        return "Test is Succesfull...";
    }

    RestTemplate template =new RestTemplate();
    public WheatherResponse getData(String city){
        String url=apiUrl+"?key="+apikey+"&q="+city;
        System.out.println("Final URL: " + url);
        Root response=template.getForObject(url,Root.class);
        WheatherResponse res=new WheatherResponse();
        res.setCity(response.getLocation().name);
        res.setRegion(response.getLocation().region);
        res.setCountry(response.getLocation().country);
        String condi=response.getCurrent().getCondition().getText();
        res.setCondition(condi);
        res.setTemprature(response.getCurrent().getTemp_c());
        return res;
    }

    @Value("${weather.api.forcast.url}")
    private String apiFirecastUrl;

    public WeatherForecast getForeCast(String city, int day){
        WeatherForecast weatherForecast=new WeatherForecast();
        WheatherResponse response= getData(city);
        weatherForecast.setResponse(response);
        WeatherForecast fresponse=new WeatherForecast();

        fresponse.setResponse(response);

        List<DayTemp> dayList=new ArrayList<>();
        String url = apiFirecastUrl + "?key=" + apikey + "&q=" + city + "&days=" + day;
        System.out.println("Final URL: " + url);
        Root apiResponse=template.getForObject(url,Root.class);
        Forecast forecast=apiResponse.getForecast();

        ArrayList<Forecastday> forcastday=forecast.getForecastday();

        for(Forecastday rs : forcastday) {
            DayTemp d = new DayTemp();

            d.setDate(rs.getDate());
            d.setMintemp(rs.getDay().mintemp_c);
            d.setMaxtemp(rs.getDay().maxtemp_c);
            d.setAvgtemp(rs.getDay().avgtemp_c);
            dayList.add(d);
        }
        fresponse.setDayTemp(dayList);
        return fresponse;
    }

}
