package org.example;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class Main {

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(11984)) {

            System.out.println("Server started on port 11984");

            while (true) {
                Socket client = serverSocket.accept(); // ждём клиента
                System.out.println("Client connected: " + client.getInetAddress());

                BufferedReader in = new BufferedReader(
                        new InputStreamReader(client.getInputStream())
                );

                String line;
                while ((line = in.readLine()) != null) {
                    System.out.println(line);
                }

                client.close();
                System.out.println("");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
