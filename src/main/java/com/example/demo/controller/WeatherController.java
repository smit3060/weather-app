package com.example.demo.controller;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.model.WeatherResponse;
import com.example.demo.service.WeatherService;

@Controller
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/weather")
    public String getWeather(@RequestParam(required = false) String city, Model model) {
        if (city != null && !city.isEmpty()) {
            WeatherResponse response = weatherService.getWeatherForecast(city);

            // Get current hour in format "yyyy-MM-dd HH:00:00"
            String currentHour = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:00:00"));

            model.addAttribute("weatherData", response.getList());
            model.addAttribute("city", city);
            model.addAttribute("currentHour", currentHour);
        }
        return "weather";
    }
}
