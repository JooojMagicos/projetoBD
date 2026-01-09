package db;

import java.sql.Connection;
import java.sql.DriverManager;

public class Database {

    private static final String URL =
            "jdbc:sqlserver://localhost:1433;" +
                    "databaseName=DeisIMDB;" +
                    "encrypt=true;" +
                    "trustServerCertificate=true";

    private static final String USER = "sa";
    private static final String PASSWORD = "BDLusofona2024";

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
