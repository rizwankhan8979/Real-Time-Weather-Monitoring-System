package rizwankhan.weather_Api.Controller;
import org.springframework.web.bind.annotation.*;
import rizwankhan.weather_Api.DataTO.WeatherForecast;

import org.springframework.beans.factory.annotation.Autowired;
import rizwankhan.weather_Api.DataTO.WheatherResponse;
import rizwankhan.weather_Api.Service.WeatherService;

@RestController
@RequestMapping("/weather")
@CrossOrigin
public class ControllerWeather {
    @Autowired
    private WeatherService service;

    @GetMapping("/{city}")
    public String getWeatherData(@PathVariable String city){
        return service.Test();
    }

    @GetMapping("/my/{city}")
    public WheatherResponse getWeather(@PathVariable String city){
        return service.getData(city);
    }

    @GetMapping("/forcast")
    public WeatherForecast getForecast(@RequestParam String city, @RequestParam int day){
        return service.getForeCast(city, day);
    }
}
