package db;

import java.sql.*;

public class DirectorQuerys {

    public static void addDirector(int id, String name) throws Exception {
        String sql = "INSERT INTO DIRECTOR(directorId, directorName) VALUES (?, ?)";

        try (Connection con = Database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.executeUpdate();
        }
    }

    public static void deleteDirector(int id) throws Exception {
        String sql = "DELETE FROM DIRECTOR WHERE directorId = ?";

        try (Connection con = Database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
