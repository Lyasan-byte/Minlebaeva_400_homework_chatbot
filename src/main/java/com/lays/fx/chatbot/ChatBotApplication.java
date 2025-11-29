package com.lays.fx.chatbot;

import com.lays.fx.chatbot.view.ChatView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class ChatBotApplication extends Application {
    private BorderPane root;
    private ChatView chatView;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        stage.setTitle("Chat Bot");
        stage.setOnCloseRequest(event -> System.exit(0));

        chatView = new ChatView();
        root = new BorderPane();

        Scene scene = new Scene(root, 500, 400);
        stage.setScene(scene);
        stage.show();

        root.setCenter(chatView.getView());

        chatView.appendMessage("Bot", "Добро пожаловать в чат-бот! Введите 'list' для списка команд.");
    }

    public ChatView getChatView() {
        return chatView;
    }
}
