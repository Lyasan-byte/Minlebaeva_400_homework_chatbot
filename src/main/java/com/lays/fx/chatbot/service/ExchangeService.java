package com.lays.fx.chatbot.service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONObject;

public class ExchangeService {

    private static final String API_URL = "https://api.exchangerate-api.com/v4/latest/";

    public String getExchangeRate(String currency) {
        try {
            String urlString = API_URL + "RUB";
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
            JSONObject rates = json.getJSONObject("rates");

            String targetCurrency = currency.toUpperCase();
            if (rates.has(targetCurrency)) {
                double rate = rates.getDouble(targetCurrency);
                return String.format("Курс %s к RUB: %.2f", targetCurrency, 1/rate);
            } else {
                return "Валюта " + targetCurrency + " не найдена";
            }

        } catch (Exception e) {
            return "Ошибка получения курса валют";
        }
    }
}
