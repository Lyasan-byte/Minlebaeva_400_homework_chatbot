package com.lays.fx.chatbot.service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONObject;

public class WeatherService {

    private static final String API_KEY = "bd5e378503939ddaee76f12ad7a97608";
    private static final String API_URL = "http://api.openweathermap.org/data/2.5/weather";

    public String getWeather(String city) {
        try {
            String urlString = String.format("%s?q=%s&appid=%s&units=metric&lang=ru",
                    API_URL, city, API_KEY);
            URL url = new URL(urlString);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            JSONObject json = new JSONObject(response.toString());
            String description = json.getJSONArray("weather")
                    .getJSONObject(0)
                    .getString("description");
            double temp = json.getJSONObject("main").getDouble("temp");
            int humidity = json.getJSONObject("main").getInt("humidity");

            return String.format("Погода в %s: %s, температура: %.1f°C, влажность: %d%%",
                    city, description, temp, humidity);

        } catch (Exception e) {
            return "Ошибка получения погоды для города: " + city;
        }
    }
}
