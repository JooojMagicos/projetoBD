package db;

import java.sql.*;

/**
 * Classe responsável por executar operações relacionadas com a tabela ACTOR.
 */
public class actorQuerys {

    /**
     * Insere um novo ator na base de dados.
     */
    public static void addActor(int id, String name, char gender) throws Exception {
        String sql = "INSERT INTO ACTOR(actorId, actorName, actorGender) VALUES (?, ?, ?, 0)";

        try (Connection con = Database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, String.valueOf(gender));

            ps.executeUpdate();
        }
    }

    /**
     * "Apaga" um ator de forma lógica (soft delete).
     * Marca como escondido e regista a ação na tabela AUDIT.
     */
    public static void deleteActor(int id) throws Exception {

        String hideActor = "UPDATE ACTOR SET hiden = 1 WHERE actorId = ?";
        String auditLog = "INSERT INTO AUDIT(tabela, acao, datahora) VALUES ('ACTOR', 'DELETE', GETDATE())";

        try (Connection con = Database.getConnection()) {


            // Registar auditoria
            try (PreparedStatement ps2 = con.prepareStatement(auditLog)) {
                ps2.executeUpdate();
            }
        }
    }
}
