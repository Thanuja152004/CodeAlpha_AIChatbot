package com.codealpha.chatbot;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        displayHeader();

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        User user = new User(name);
        ChatBot chatBot = new ChatBot(user);

        System.out.println();
        System.out.println(user.getPersonalizedGreeting());

        int choice;

        do {

            displayMenu();

            choice = readMenuChoice(scanner);

            switch (choice) {

                case 1:
                    startChat(scanner, chatBot);
                    break;

                case 2:
                    chatBot.displayChatHistory();
                    break;

                case 3:
                    chatBot.clearChatHistory();
                    break;

                case 4:
                    displayHelp();
                    break;

                case 5:
                    System.out.println();
                    System.out.println(
                            "Thank you for using Smart Assistant Chatbot!");
                    break;

                default:
                    System.out.println(
                            "Invalid choice. Select a number from 1 to 5.");
            }

        } while (choice != 5);

        scanner.close();
    }

    private static void displayHeader() {

        System.out.println("==============================================");
        System.out.println("        SMART ASSISTANT AI CHATBOT");
        System.out.println("==============================================");
    }

    private static void displayMenu() {

        System.out.println();
        System.out.println("================ MAIN MENU =================");
        System.out.println("1. Chat with Bot");
        System.out.println("2. View Chat History");
        System.out.println("3. Clear Chat History");
        System.out.println("4. Help");
        System.out.println("5. Exit");
        System.out.println("============================================");
        System.out.print("Enter your choice: ");
    }

    private static int readMenuChoice(Scanner scanner) {

        while (!scanner.hasNextInt()) {

            System.out.print(
                    "Invalid input. Enter a number from 1 to 5: ");

            scanner.next();
        }

        int choice = scanner.nextInt();
        scanner.nextLine();

        return choice;
    }

    private static void startChat(
            Scanner scanner,
            ChatBot chatBot) {

        System.out.println();
        System.out.println("============== CHAT MODE ==================");
        System.out.println(
                "Type 'back' to return to the main menu.");
        System.out.println(
                "Type 'bye' or 'exit' to end the conversation.");
        System.out.println("===========================================");

        while (true) {

            System.out.print("\nYou : ");
            String message = scanner.nextLine().trim();

            if (message.equalsIgnoreCase("back")) {
                System.out.println(
                        "Returning to the main menu...");
                break;
            }

            String response = chatBot.chat(message);

            System.out.println("Bot : " + response);

            if (message.equalsIgnoreCase("bye")
                    || message.equalsIgnoreCase("exit")
                    || message.equalsIgnoreCase("quit")) {

                break;
            }
        }
    }

    private static void displayHelp() {

        System.out.println();
        System.out.println("================ HELP =====================");
        System.out.println("You can ask questions such as:");
        System.out.println("- Hi or Hello");
        System.out.println("- How are you?");
        System.out.println("- What is your name?");
        System.out.println("- What is my name?");
        System.out.println("- What can you do?");
        System.out.println("- What is Java?");
        System.out.println("- What is OOP?");
        System.out.println("- What is SQL?");
        System.out.println("- What is Git?");
        System.out.println("- What is GitHub?");
        System.out.println("- What is HTML?");
        System.out.println("- What is CSS?");
        System.out.println("- What is JavaScript?");
        System.out.println("- What is file handling?");
        System.out.println("- Tell me a joke");
        System.out.println("- Motivate me");
        System.out.println("- What is today's date?");
        System.out.println("- What is the current time?");
        System.out.println("- Calculate 25 + 10");
        System.out.println("- 100 / 5");
        System.out.println("- Type 'back' to return to the menu");
        System.out.println("===========================================");
    }
}