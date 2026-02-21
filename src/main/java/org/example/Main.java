package org.example;

import org.example.db.SchemaService;
import org.example.net.ClientHandler;

import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {

    private static final int PORT = 11984;
    private static final int THREADS = 8; // можно менять

    public static void main(String[] args) throws Exception {

        SchemaService.init();

        ExecutorService pool = Executors.newFixedThreadPool(THREADS);

        try (ServerSocket server = new ServerSocket(PORT)) {
            System.out.println("Server started on port " + PORT);

            while (true) {
                Socket client = server.accept();

                pool.submit(() -> {
                    try {
                        ClientHandler.handle(client);
                    } catch (Exception e) {
                        e.printStackTrace();
                        try {
                            client.close();
                        } catch (Exception ignored) {}
                    }
                });
            }
        }
    }
}
