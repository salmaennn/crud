package crudapp;

import java.sql.Connection;
import java.sql.DriverManager;

public class Database {
    private static final String URL = "jdbc:mysql://localhost:3306/testdb?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "root123"; // ⚠️ VOTRE MOT DE PASSE
    
    static {
        System.out.println("=== DEBUG Database.java ===");
        System.out.println("URL: " + URL);
        System.out.println("USER: " + USER);
    }
    
    public static Connection getConnection() {
        try {
            System.out.println("Tentative de connexion à MySQL...");
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Connexion MySQL réussie !");
            return conn;
        } catch (Exception e) {
            System.err.println("❌ ERREUR de connexion MySQL:");
            e.printStackTrace();
            return null;
        }
    }
}