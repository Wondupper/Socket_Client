package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Main {
    static void main() {
        int port = 8080;
        String address = "localhost";
        try (Socket socket = new Socket(address, port);
             BufferedReader serverIn = new BufferedReader(
                     new InputStreamReader(socket.getInputStream()));
             PrintWriter serverOut = new PrintWriter(
                     socket.getOutputStream(), true);
             BufferedReader consoleIn = new BufferedReader(
                     new InputStreamReader(System.in))) {

            System.out.println("Подключено к серверу " + address + ":" + port);
            while (true) {
                String response = serverIn.readLine();

                if (response == null || response.equals("Bye!")) {
                    System.out.println("Соединение закрыто сервером.");
                    break;
                }

                System.out.println("Сервер: " + response);

                String userInput = consoleIn.readLine();
                if (userInput.isBlank()) {
                    System.out.println("Ввод завершён.");
                    break;
                }

                serverOut.println(userInput);
            }
            System.out.println("Клиент завершает работу.");

        } catch (IOException e) {
            System.err.println("Ошибка подключения: " + e.getMessage());
        }
    }
}
