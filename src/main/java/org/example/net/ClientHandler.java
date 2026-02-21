package org.example.net;

import com.fasterxml.jackson.databind.JsonNode;
import org.example.db.InsertService;
import org.example.handler.JsonHandler;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.Socket;

public class ClientHandler {

    public static void handle(Socket client) throws Exception {

        try (
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(client.getInputStream())
                )
        ) {
            String json = in.readLine();
            if (json == null || json.isEmpty()) {
                return;
            }

            JsonNode node = JsonHandler.parse(json);

            if (JsonHandler.isRegister(node)) {
                InsertService.insertRegister(node);
                System.out.println("Register saved");
                return;
            }

            if (JsonHandler.isMetrics(node)) {
                JsonNode agentIdNode = node.get("agentId");
                if (agentIdNode == null) {
                    System.out.println("Metrics without agentId ignored");
                    return;
                }

                InsertService.insertMetrics(node, agentIdNode.asText());
                System.out.println("Metrics saved");
            }
        } finally {
            client.close();
        }
    }
}
