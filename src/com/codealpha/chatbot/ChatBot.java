package com.codealpha.chatbot;

public class ChatBot {

    private final User user;
    private final ResponseEngine responseEngine;
    private final FileManager fileManager;

    public ChatBot(User user) {

        this.user = user;
        this.responseEngine = new ResponseEngine();
        this.fileManager = new FileManager();

        fileManager.startNewSession(user.getName());
    }

    public String chat(String userMessage) {

        String response =
                responseEngine.getResponse(userMessage, user);

        fileManager.saveChat(userMessage, response);

        return response;
    }

    public void displayChatHistory() {
        fileManager.displayChatHistory();
    }

    public void clearChatHistory() {

        if (fileManager.clearChatHistory()) {
            System.out.println(
                    "Chat history cleared successfully.");
        } else {
            System.out.println(
                    "Unable to clear chat history.");
        }
    }

    public User getUser() {
        return user;
    }
}