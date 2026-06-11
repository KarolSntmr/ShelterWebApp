package com.shelter.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/shelter_db";
    private static final String USER = "root";
    private static final String PASSWORD = "=PiniSuJazz97";

    private static Connection connection = null;

    public static Connection getConnection() {
        if (connection == null) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("✅ Conexión exitosa a MySQL");
            } catch (ClassNotFoundException e) {
                System.err.println("❌ Driver JDBC no encontrado");
            } catch (SQLException e) {
                System.err.println("❌ Error de conexión: " + e.getMessage());
            }
        }
        return connection;
    }

    public static void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                connection = null;
                System.out.println("🔌 Conexión cerrada");
            } catch (SQLException e) {
                System.err.println("❌ Error al cerrar conexión");
            }
        }
    }
}
