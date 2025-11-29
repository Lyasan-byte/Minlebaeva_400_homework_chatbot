package com.lays.fx.chatbot.view;


import com.lays.fx.chatbot.service.CommandHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class ChatView {
    private BorderPane view;
    private TextArea chatArea;
    private TextField inputField;
    private Button sendButton;
    private CommandHandler commandHandler;

    public ChatView() {
        commandHandler = new CommandHandler();
        initializeView();
        setupEventHandlers();
    }

    private void initializeView() {
        view = new BorderPane();
        view.setPadding(new Insets(10));

        chatArea = new TextArea();
        chatArea.setEditable(false);
        chatArea.setWrapText(true);
        chatArea.setPrefHeight(300);

        HBox inputPanel = new HBox(10);
        inputPanel.setPadding(new Insets(10, 0, 0, 0));
        inputPanel.setAlignment(Pos.CENTER_LEFT);

        inputField = new TextField();
        inputField.setPromptText("Введите команду...");
        HBox.setHgrow(inputField, Priority.ALWAYS);

        sendButton = new Button("Отправить");

        inputPanel.getChildren().addAll(inputField, sendButton);

        VBox mainContainer = new VBox(10);
        mainContainer.getChildren().addAll(chatArea, inputPanel);
        VBox.setVgrow(chatArea, Priority.ALWAYS);

        view.setCenter(mainContainer);
    }

    private void setupEventHandlers() {
        sendButton.setOnAction(e -> sendMessage());

        inputField.setOnAction(e -> sendMessage());
    }

    private void sendMessage() {
        String message = inputField.getText().trim();
        if (!message.isEmpty()) {

            appendMessage("Вы", message);

            String response = commandHandler.handleCommand(message);
            appendMessage("Bot", response);

            inputField.clear();

            if (message.toLowerCase().startsWith("quit")) {
                appendMessage("Bot", "Вы вернулись на главную страницу чата");
            }
        }
    }

    public void appendMessage(String sender, String message) {
        chatArea.appendText(sender + ": " + message + "\n\n");

        chatArea.setScrollTop(Double.MAX_VALUE);
    }

    public BorderPane getView() {
        return view;
    }
}