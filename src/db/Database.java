package db;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 * Classe responsável por gerir a ligação à base de dados SQL Server.
 * <p>
 * Esta classe fornece um método estático para obter uma conexão com a base de dados
 * DeisIMDB, utilizando JDBC.
 * </p>
 *
 * <p>
 * A ligação é feita para um servidor SQL Server a correr em localhost na porta 1433,
 * com autenticação através do utilizador "sa".
 * </p>
 */
public class Database {

    /**
     * URL de conexão JDBC para o SQL Server.
     * <p>
     * Define o servidor, a base de dados e as opções de segurança.
     * </p>
     */
    private static final String URL =
            "jdbc:sqlserver://localhost:1433;" +
                    "databaseName=DeisIMDB;" +
                    "encrypt=true;" +
                    "trustServerCertificate=true";

    /**
     * Utilizador da base de dados.
     */
    private static final String USER = "sa";

    /**
     * Palavra-passe da base de dados.
     */
    private static final String PASSWORD = "BDLusofona2024";

    /**
     * Obtém uma ligação ativa à base de dados.
     *
     * @return objeto {@link Connection} com a ligação ativa à base de dados
     * @throws Exception caso ocorra algum erro na tentativa de ligação
     */
    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
