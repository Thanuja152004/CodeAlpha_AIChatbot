package com.codealpha.chatbot;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class ResponseEngine {

    private final Calculator calculator;
    private final Random random;

    private final String[] jokes = {
            "Why do programmers prefer dark mode? Because light attracts bugs!",
            "Why did the Java developer wear glasses? Because they could not C sharp!",
            "There are 10 types of people: those who understand binary and those who do not."
    };

    private final String[] motivations = {
            "Believe in yourself. Small progress every day leads to big success.",
            "Do not fear mistakes. Every error teaches you something valuable.",
            "Consistency is more important than perfection.",
            "Your current struggle is preparing you for future success."
    };

    public ResponseEngine() {
        calculator = new Calculator();
        random = new Random();
    }

    public String getResponse(String input, User user) {

        if (input == null || input.trim().isEmpty()) {
            return "Please enter a message.";
        }

        String message = input.toLowerCase().trim();

        // Calculator
        if (message.matches(".*\\d.*[+\\-*/%].*\\d.*")) {
            return calculator.calculate(input);
        }

        // Greetings
        if (message.equals("hi")
                || message.equals("hello")
                || message.equals("hey")
                || message.equals("good morning")
                || message.equals("good afternoon")
                || message.equals("good evening")) {

            return "Hello, " + user.getName()
                    + "! How can I help you today?";
        }

        // User wellbeing
        if (message.contains("how are you")) {
            return "I am doing well. Thank you for asking! How can I help you?";
        }

        // Bot identity
        if (message.contains("your name")
                || message.contains("who are you")) {

            return "I am Smart Assistant Chatbot, a Java-based rule-driven assistant.";
        }

        // User identity
        if (message.contains("my name")) {
            return "Your name is " + user.getName() + ".";
        }

        // Capabilities
        if (message.contains("what can you do")
                || message.equals("help")
                || message.contains("commands")) {

            return "I can answer basic programming FAQs, calculate arithmetic expressions, "
                    + "show the date and time, tell jokes, provide motivation, "
                    + "and save our conversation history.";
        }

        // Date
        if (message.contains("date")
                || message.contains("today's day")
                || message.contains("today")) {

            LocalDate currentDate = LocalDate.now();

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("dd MMMM yyyy");

            return "Today's date is "
                    + currentDate.format(formatter)
                    + ".";
        }

        // Time
        if (message.contains("time")) {

            LocalTime currentTime = LocalTime.now();

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("hh:mm a");

            return "The current time is "
                    + currentTime.format(formatter)
                    + ".";
        }

        // GitHub must be checked before Git
        if (message.contains("github")) {

            return "GitHub is a cloud-based platform used to host Git repositories, "
                    + "collaborate on code, review changes, and manage software projects.";
        }

        // Java
        if (message.contains("java")) {

            return "Java is a high-level, object-oriented programming language. "
                    + "It is widely used for backend, web, desktop, Android, "
                    + "and enterprise application development.";
        }

        // OOP
        if (message.contains("oop")
                || message.contains("object oriented")) {

            return "OOP means Object-Oriented Programming. Its main principles are "
                    + "encapsulation, inheritance, polymorphism, and abstraction.";
        }

        // SQL
        if (message.contains("sql")) {

            return "SQL stands for Structured Query Language. "
                    + "It is used to create, read, update, and delete data "
                    + "in relational databases.";
        }

        // Git
        if (message.contains("git")) {

            return "Git is a distributed version-control system used to track "
                    + "changes in source code and collaborate with developers.";
        }

        // HTML
        if (message.contains("html")) {

            return "HTML stands for HyperText Markup Language. "
                    + "It defines the structure of web pages.";
        }

        // CSS
        if (message.contains("css")) {

            return "CSS stands for Cascading Style Sheets. "
                    + "It is used to style and design web pages.";
        }

        // JavaScript
        if (message.contains("javascript")) {

            return "JavaScript is a programming language used to add "
                    + "interactivity and dynamic behaviour to websites.";
        }

        // File handling
        if (message.contains("file handling")) {

            return "File handling allows a program to create, read, write, "
                    + "append, and manage data stored in files.";
        }

        // Joke
        if (message.contains("joke")) {

            return jokes[random.nextInt(jokes.length)];
        }

        // Motivation
        if (message.contains("motivate")
                || message.contains("motivation")
                || message.contains("inspire")) {

            return motivations[random.nextInt(motivations.length)];
        }

        // Thanks
        if (message.contains("thank")) {

            return "You are welcome, "
                    + user.getName()
                    + "! I am happy to help.";
        }

        // Exit
        if (message.equals("bye")
                || message.equals("exit")
                || message.equals("quit")) {

            return "Goodbye, "
                    + user.getName()
                    + "! Have a wonderful day.";
        }

        return "I could not understand that question. "
                + "Try asking about Java, OOP, SQL, Git, GitHub, HTML, CSS, "
                + "JavaScript, date, time, jokes, motivation, or calculations.";
    }
}