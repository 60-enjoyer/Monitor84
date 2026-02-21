package org.example.db;

import java.sql.Connection;
import java.sql.Statement;

public class SchemaService {

    public static void init() throws Exception {
        Connection c = Database.getConnection();
        Statement st = c.createStatement();

        st.execute("""
            CREATE TABLE IF NOT EXISTS agents (
                agent_id TEXT PRIMARY KEY,
                agent_name TEXT,
                hostname TEXT,
                os_name TEXT,
                os_version TEXT,
                architecture TEXT,
                mac_address TEXT,
                total_ram BIGINT,
                total_disk BIGINT,
                cpu_vendor TEXT,
                cpu_model TEXT,
                physical_cores INT,
                logical_cores INT,
                max_frequency BIGINT
            )
        """);

        st.execute("""
            CREATE TABLE IF NOT EXISTS metrics (
                id BIGSERIAL PRIMARY KEY,
                agent_id TEXT,
                ts TIMESTAMP,
                cpu_load DOUBLE PRECISION,
                available_ram BIGINT,
                free_disk BIGINT,
                bytes_sent BIGINT,
                bytes_received BIGINT,
                system_uptime BIGINT
            )
        """);

        st.close();
        System.out.println("Schema initialized");
    }
}
