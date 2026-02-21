package org.example.db;

import com.fasterxml.jackson.databind.JsonNode;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;

public class InsertService {

    public static void insertRegister(JsonNode n) throws Exception {
        Connection c = Database.getConnection();

        PreparedStatement ps = c.prepareStatement("""
        INSERT INTO agents (
            agent_id,
            agent_name,
            hostname,
            os_name,
            os_version,
            architecture,
            mac_address,
            total_ram,
            total_disk,
            cpu_vendor,
            cpu_model,
            physical_cores,
            logical_cores,
            max_frequency
        ) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)
        ON CONFLICT (agent_id) DO NOTHING
    """);


        ps.setString(1, n.get("agentId").asText());
        ps.setString(2, n.get("agentName").asText());
        ps.setString(3, n.get("hostname").asText());
        ps.setString(4, n.get("osName").asText());
        ps.setString(5, n.get("osVersion").asText());
        ps.setString(6, n.get("architecture").asText());
        ps.setString(7, n.get("macAddress").asText());
        ps.setLong(8, n.get("totalRam").asLong());
        ps.setLong(9, n.get("totalDisk").asLong());
        ps.setString(10, n.get("vendor").asText());
        ps.setString(11, n.get("model").asText());
        ps.setInt(12, n.get("physicalCores").asInt());
        ps.setInt(13, n.get("logicalCores").asInt());
        ps.setLong(14, n.get("maxFrequency").asLong());

        ps.executeUpdate();
        ps.close();
    }

    public static void insertMetrics(JsonNode n, String agentId) throws Exception {
        Connection c = Database.getConnection();

        PreparedStatement ps = c.prepareStatement("""
            INSERT INTO metrics
            (agent_id, ts, cpu_load, available_ram, free_disk,
             bytes_sent, bytes_received, system_uptime)
            VALUES (?,?,?,?,?,?,?,?)
        """);

        ps.setString(1, agentId);
        ps.setTimestamp(2, new Timestamp(n.get("timestamp").asLong()));
        ps.setDouble(3, n.get("cpuLoad").asDouble());
        ps.setLong(4, n.get("availableRam").asLong());
        ps.setLong(5, n.get("freeDisk").asLong());
        ps.setLong(6, n.get("bytesSent").asLong());
        ps.setLong(7, n.get("bytesReceived").asLong());
        ps.setLong(8, n.get("systemUptime").asLong());

        ps.executeUpdate();
        ps.close();
    }
}
