package com.codealpha.chatbot;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FileManager {

    private static final String FILE_NAME = "chat_history.txt";

    public void startNewSession(String userName) {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm a");

        try (BufferedWriter writer =
                     new BufferedWriter(
                             new FileWriter(FILE_NAME, true))) {

            writer.newLine();
            writer.write("================================================");
            writer.newLine();
            writer.write("New Chat Session");
            writer.newLine();
            writer.write("User: " + userName);
            writer.newLine();
            writer.write("Started: "
                    + LocalDateTime.now().format(formatter));
            writer.newLine();
            writer.write("================================================");
            writer.newLine();

        } catch (IOException e) {

            System.out.println(
                    "Warning: Unable to create the chat session file.");
        }
    }

    public void saveChat(
            String userMessage,
            String botResponse) {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm:ss a");

        try (BufferedWriter writer =
                     new BufferedWriter(
                             new FileWriter(FILE_NAME, true))) {

            writer.write("["
                    + LocalDateTime.now().format(formatter)
                    + "]");
            writer.newLine();

            writer.write("User : " + userMessage);
            writer.newLine();

            writer.write("Bot  : " + botResponse);
            writer.newLine();

            writer.write("------------------------------------------------");
            writer.newLine();

        } catch (IOException e) {

            System.out.println(
                    "Warning: Unable to save chat history.");
        }
    }

    public void displayChatHistory() {

        File file = new File(FILE_NAME);

        if (!file.exists() || file.length() == 0) {
            System.out.println("No previous chat history found.");
            return;
        }

        System.out.println();
        System.out.println("============== CHAT HISTORY ==============");

        try (BufferedReader reader =
                     new BufferedReader(
                             new FileReader(FILE_NAME))) {

            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {

            System.out.println(
                    "Unable to read chat history.");
        }

        System.out.println("==========================================");
    }

    public boolean clearChatHistory() {

        try (BufferedWriter writer =
                     new BufferedWriter(
                             new FileWriter(FILE_NAME))) {

            writer.write("");
            return true;

        } catch (IOException e) {

            return false;
        }
    }
}