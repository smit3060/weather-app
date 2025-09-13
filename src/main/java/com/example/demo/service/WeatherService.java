package com.example.demo.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.demo.model.WeatherResponse;

@Service
public class WeatherService {

    @Value("${weather.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    public WeatherResponse getWeatherForecast(String city) {
        String url = "https://api.openweathermap.org/data/2.5/forecast?q=" + city
                + "&units=metric&appid=" + apiKey;
        return restTemplate.getForObject(url, WeatherResponse.class);
    }
}
