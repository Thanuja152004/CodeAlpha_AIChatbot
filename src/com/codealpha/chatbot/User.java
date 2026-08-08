package com.codealpha.chatbot;

public class User {

    private String name;

    public User(String name) {
        setName(name);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {

        if (name == null || name.trim().isEmpty()) {
            this.name = "User";
        } else {
            this.name = name.trim();
        }
    }

    public String getPersonalizedGreeting() {
        return "Hello, " + name
                + "! I am your Smart Assistant Chatbot.";
    }
}