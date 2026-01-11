package db;

import java.sql.*;

/**
 * Classe responsável por executar operações relacionadas com a tabela ACTOR na base de dados.
 * <p>
 * Esta classe contém métodos para inserir e remover atores da base de dados.
 * Utiliza ligações JDBC através da classe {@link Database}.
 * </p>
 */
public class actorQuerys {

    /**
     * Insere um novo ator na base de dados.
     *
     * @param id     Identificador único do ator
     * @param name   Nome do ator
     * @param gender Género do ator (ex: 'M' ou 'F')
     * @throws Exception caso ocorra algum erro na operação de inserção
     */
    public static void addActor(int id, String name, char gender) throws Exception {
        String sql = "INSERT INTO ACTOR(actorId, actorName, actorGender) VALUES (?, ?, ?)";

        try (Connection con = Database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, String.valueOf(gender));

            ps.executeUpdate();
        }
    }

    /**
     * Remove um ator da base de dados com base no seu identificador.
     *
     * @param id Identificador do ator a remover
     * @throws Exception caso ocorra algum erro na operação de remoção
     */
    public static void deleteActor(int id) throws Exception {
        String sql = "DELETE FROM ACTOR WHERE actorId = ?";

        try (Connection con = Database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
