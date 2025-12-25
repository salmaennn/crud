package crudapp;

import java.sql.*;
import java.util.*;

public class UserDAO {
    
    public List<User> getAllUsers() {
        List<User> list = new ArrayList<>();
        String sql = "SELECT * FROM user";
        
        System.out.println("DEBUG: Exécution de getAllUsers()");
        
        try (Connection conn = Database.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            
            System.out.println("DEBUG: Connexion établie, exécution de la requête");
            
            while (rs.next()) {
                User user = new User(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getString("email")
                );
                list.add(user);
                System.out.println("DEBUG: Utilisateur trouvé - " + user.getNom());
            }
            
            System.out.println("DEBUG: " + list.size() + " utilisateurs chargés");
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur SQL dans getAllUsers():");
            System.err.println("Message: " + e.getMessage());
            System.err.println("SQL State: " + e.getSQLState());
            System.err.println("Error Code: " + e.getErrorCode());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("❌ Erreur générale dans getAllUsers():");
            e.printStackTrace();
        }
        
        return list;
    }
    
    public boolean insertUser(User u) {
        String sql = "INSERT INTO user(nom, email) VALUES (?, ?)";
        
        System.out.println("DEBUG: Tentative d'insertion - " + u.getNom() + ", " + u.getEmail());
        
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, u.getNom());
            ps.setString(2, u.getEmail());
            
            int rowsAffected = ps.executeUpdate();
            System.out.println("DEBUG: " + rowsAffected + " ligne(s) insérée(s)");
            
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur SQL dans insertUser():");
            System.err.println("Message: " + e.getMessage());
            System.err.println("SQL State: " + e.getSQLState());
            System.err.println("Error Code: " + e.getErrorCode());
            e.printStackTrace();
            return false;
        } catch (Exception e) {
            System.err.println("❌ Erreur générale dans insertUser():");
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean updateUser(User u) {
        String sql = "UPDATE user SET nom = ?, email = ? WHERE id = ?";
        
        System.out.println("DEBUG: Tentative de mise à jour ID " + u.getId());
        
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, u.getNom());
            ps.setString(2, u.getEmail());
            ps.setInt(3, u.getId());
            
            int rowsAffected = ps.executeUpdate();
            System.out.println("DEBUG: " + rowsAffected + " ligne(s) mise(s) à jour");
            
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur SQL dans updateUser():");
            System.err.println("Message: " + e.getMessage());
            System.err.println("SQL State: " + e.getSQLState());
            System.err.println("Error Code: " + e.getErrorCode());
            e.printStackTrace();
            return false;
        } catch (Exception e) {
            System.err.println("❌ Erreur générale dans updateUser():");
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean deleteUser(int id) {
        String sql = "DELETE FROM user WHERE id = ?";
        
        System.out.println("DEBUG: Tentative de suppression ID " + id);
        
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            
            int rowsAffected = ps.executeUpdate();
            System.out.println("DEBUG: " + rowsAffected + " ligne(s) supprimée(s)");
            
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur SQL dans deleteUser():");
            System.err.println("Message: " + e.getMessage());
            System.err.println("SQL State: " + e.getSQLState());
            System.err.println("Error Code: " + e.getErrorCode());
            e.printStackTrace();
            return false;
        } catch (Exception e) {
            System.err.println("❌ Erreur générale dans deleteUser():");
            e.printStackTrace();
            return false;
        }
    }
    
    // Méthode utilitaire pour tester la connexion
    public boolean testConnection() {
        try (Connection conn = Database.getConnection()) {
            return conn != null && !conn.isClosed();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Méthode pour créer la table si elle n'existe pas
    public void createTableIfNotExists() {
        String sql = "CREATE TABLE IF NOT EXISTS user (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "nom VARCHAR(100), " +
                    "email VARCHAR(150))";
        
        try (Connection conn = Database.getConnection();
             Statement st = conn.createStatement()) {
            
            st.execute(sql);
            System.out.println("✅ Table 'user' vérifiée/créée");
            
        } catch (Exception e) {
            System.err.println("❌ Erreur création table:");
            e.printStackTrace();
        }
    }
}