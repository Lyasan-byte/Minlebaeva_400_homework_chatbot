package com.lays.fx.chatbot.service;

public class CommandHandler {
    private WeatherService weatherService;
    private ExchangeService exchangeService;

    public CommandHandler() {
        this.weatherService = new WeatherService();
        this.exchangeService = new ExchangeService();
    }

    public String handleCommand(String input) {
        if (input == null || input.trim().isEmpty()) {
            return "Введите команду. Для списка команд введите 'list'";
        }

        String[] parts = input.trim().split("\\s+", 2);
        String command = parts[0].toLowerCase();
        String argument = parts.length > 1 ? parts[1] : "";

        switch (command) {
            case "list":
                return getCommandList();

            case "weather":
                if (argument.isEmpty()) {
                    return "Укажите город. Пример: weather Moscow";
                }
                return weatherService.getWeather(argument);

            case "exchange":
            case "rate":
                if (argument.isEmpty()) {
                    return "Укажите валюту. Пример: exchange USD";
                }
                return exchangeService.getExchangeRate(argument);

            case "quit":
                return "Возврат на главную страницу";

            default:
                return "Неизвестная команда: " + command + ". Введите 'list' для списка команд";
        }
    }

    private String getCommandList() {
        return "Доступные команды:\n" +
                "• list - список команд\n" +
                "• weather [город] - погода в указанном городе\n" +
                "• exchange [валюта] или rate [валюта] - курс валюты к рублю\n" +
                "• quit - возврат на главную страницу";
    }
}