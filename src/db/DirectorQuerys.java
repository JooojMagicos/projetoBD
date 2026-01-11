package db;

import java.sql.*;

/**
 * Classe responsável por executar operações relacionadas com a tabela DIRECTOR.
 */
public class DirectorQuerys {

    /**
     * Insere um novo realizador na base de dados.
     */
    public static void addDirector(int id, String name) throws Exception {
        String sql = "INSERT INTO DIRECTOR(directorId, directorName, hiden) VALUES (?, ?, 0)";

        try (Connection con = Database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.executeUpdate();
        }
    }

    /**
     * "Apaga" um diretor de forma lógica (soft delete).
     * Marca como escondido e regista a ação na tabela AUDIT.
     */
    public static void deleteDirector(int id) throws Exception {

        String hideDirector = "UPDATE DIRECTOR SET hiden = 1 WHERE directorId = ?";
        String auditLog = "INSERT INTO AUDIT(tabela, acao, datahora) VALUES ('DIRECTOR', 'DELETE', GETDATE())";

        try (Connection con = Database.getConnection()) {

            // Marcar como escondido
            try (PreparedStatement ps1 = con.prepareStatement(hideDirector)) {
                ps1.setInt(1, id);
                ps1.executeUpdate();
            }

            // Registar auditoria
            try (PreparedStatement ps2 = con.prepareStatement(auditLog)) {
                ps2.executeUpdate();
            }
        }
    }
}
