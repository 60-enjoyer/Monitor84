package org.example.handler;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonHandler {

    private static final ObjectMapper mapper = new ObjectMapper();

    public static JsonNode parse(String json) throws Exception {
        return mapper.readTree(json);
    }

    public static boolean isRegister(JsonNode n) {
        return n.has("agentName") && n.has("hostname") && n.has("totalRam");
    }


    public static boolean isMetrics(JsonNode n) {
        return n.has("cpuLoad") && n.has("timestamp") && n.has("agentId");
    }

}
