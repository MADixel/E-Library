package ru.vsu.cs.MADpixel.ELibrary;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

import static ru.vsu.cs.MADpixel.ELibrary.infrastructure.persistence.jdbc.DatabaseConnection.getConnection;

public class ClearDB {
    public static void main(String[] args) throws SQLException {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute("DO $$ DECLARE r RECORD; BEGIN "
                    + "FOR r IN (SELECT tablename FROM pg_tables WHERE schemaname = 'public') "
                    + "LOOP EXECUTE 'TRUNCATE TABLE ' || quote_ident(r.tablename) || ' CASCADE'; "
                    + "END LOOP; END $$;");

            System.out.println("All tables cleared (TRUNCATE CASCADE)");
        }
    }
}
