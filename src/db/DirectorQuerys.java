package db;

import java.sql.*;

/**
 * Classe responsável por executar operações relacionadas com a tabela DIRECTOR na base de dados.
 * <p>
 * Contém métodos para inserir e remover realizadores utilizando JDBC.
 * As ligações são geridas através da classe {@link Database}.
 * </p>
 */
public class DirectorQuerys {

    /**
     * Insere um novo realizador na base de dados.
     *
     * @param id   Identificador único do realizador
     * @param name Nome do realizador
     * @throws Exception caso ocorra algum erro na operação de inserção
     */
    public static void addDirector(int id, String name) throws Exception {
        String sql = "INSERT INTO DIRECTOR(directorId, directorName) VALUES (?, ?)";

        try (Connection con = Database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.executeUpdate();
        }
    }

    /**
     * Remove um realizador da base de dados com base no seu identificador.
     *
     * @param id Identificador do realizador a remover
     * @throws Exception caso ocorra algum erro na operação de remoção
     */
    public static void deleteDirector(int id) throws Exception {
        String sql = "DELETE FROM DIRECTOR WHERE directorId = ?";

        try (Connection con = Database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
