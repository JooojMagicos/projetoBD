package db;

import java.sql.*;

/**
 * Classe responsável por executar chamadas a stored procedures da base de dados.
 * <p>
 * Esta classe contém vários métodos que executam procedimentos armazenados (CALL)
 * e devolvem os resultados formatados como texto.
 * </p>
 * <p>
 * Utiliza ligações JDBC fornecidas pela classe {@link Database}.
 * </p>
 */
public class Execs {

    /**
     * Obtém um único resultado de um ResultSet e formata-o como texto.
     *
     * @param rs   ResultSet devolvido pela query
     * @param cols Colunas a extrair do ResultSet
     * @return String formatada com os valores das colunas ou "Sem resultados."
     * @throws Exception caso ocorra algum erro ao aceder ao ResultSet
     */
    private static String getSingleResult(ResultSet rs, String... cols) throws Exception {
        if (!rs.next()) return "Sem resultados.";
        StringBuilder sb = new StringBuilder();
        for (String c : cols) {
            sb.append(c).append(": ").append(rs.getString(c)).append("\n");
        }
        return sb.toString();
    }

    /**
     * Conta o número de filmes lançados num determinado mês e ano.
     */
    public static String countMoviesMonthYear(int month, int year) throws Exception {
        CallableStatement cs = Database.getConnection()
                .prepareCall("{CALL COUNT_MOVIES_MONTH_YEAR(?,?)}");
        cs.setInt(1, month);
        cs.setInt(2, year);
        ResultSet rs = cs.executeQuery();
        return getSingleResult(rs, "total_movies");
    }

    /**
     * Conta o número de filmes realizados por um determinado realizador.
     */
    public static String countMoviesDirector(String name) throws Exception {
        CallableStatement cs = Database.getConnection()
                .prepareCall("{CALL COUNT_MOVIES_DIRECTOR(?)}");
        cs.setString(1, name);
        ResultSet rs = cs.executeQuery();
        return getSingleResult(rs, "directorName", "total_movies");
    }

    /**
     * Conta o número de atores que participaram em filmes entre dois anos.
     */
    public static String countActorsIn2Years(int y1, int y2) throws Exception {
        CallableStatement cs = Database.getConnection()
                .prepareCall("{CALL COUNT_ACTORS_IN_2_YEARS(?,?)}");
        cs.setInt(1, y1);
        cs.setInt(2, y2);
        ResultSet rs = cs.executeQuery();
        return getSingleResult(rs, "total_actors");
    }

    /**
     * Conta filmes entre dois anos com número de atores dentro de um intervalo.
     */
    public static String countMoviesBetweenYearsActors(int ys, int ye, int min, int max) throws Exception {
        CallableStatement cs = Database.getConnection()
                .prepareCall("{CALL COUNT_MOVIES_BETWEEN_YEARS_WITH_N_ACTORS(?,?,?,?)}");
        cs.setInt(1, ys);
        cs.setInt(2, ye);
        cs.setInt(3, min);
        cs.setInt(4, max);
        ResultSet rs = cs.executeQuery();
        return getSingleResult(rs, "total_movies");
    }

    /**
     * Obtém os filmes de um ator num determinado ano.
     */
    public static String getMoviesActorYear(int year, String name) throws Exception {
        CallableStatement cs = Database.getConnection()
                .prepareCall("{CALL GET_MOVIES_ACTOR_YEAR(?,?)}");
        cs.setInt(1, year);
        cs.setString(2, name);
        ResultSet rs = cs.executeQuery();
        return buildList(rs, "movieId", "movieName", "movieReleaseDate");
    }

    /**
     * Obtém filmes que tenham atores cujo nome contenha determinado texto.
     */
    public static String getMoviesWithActorContaining(String name) throws Exception {
        CallableStatement cs = Database.getConnection()
                .prepareCall("{CALL GET_MOVIES_WITH_ACTOR_CONTAINING(?)}");
        cs.setString(1, name);
        ResultSet rs = cs.executeQuery();
        return buildList(rs, "movieId", "movieName", "actorName");
    }

    /**
     * Obtém os 4 anos com mais filmes contendo determinado texto no nome.
     */
    public static String getTop4YearsMoviesContaining(String txt) throws Exception {
        CallableStatement cs = Database.getConnection()
                .prepareCall("{CALL GET_TOP_4_YEARS_WITH_MOVIES_CONTAINING(?)}");
        cs.setString(1, txt);
        ResultSet rs = cs.executeQuery();
        return buildList(rs, "movieYear", "total_movies");
    }

    /**
     * Obtém atores que mais trabalharam com um determinado realizador.
     */
    public static String getActorsByDirector(int num, String name) throws Exception {
        CallableStatement cs = Database.getConnection()
                .prepareCall("{CALL GET_ACTORS_BY_DIRECTOR(?,?)}");
        cs.setInt(1, num);
        cs.setString(2, name);
        ResultSet rs = cs.executeQuery();
        return buildList(rs, "actorId", "actorName", "num_filmes_com_diretor");
    }

    /**
     * Obtém o mês com mais filmes num determinado ano.
     */
    public static String topMonthMovieCount(int year) throws Exception {
        CallableStatement cs = Database.getConnection()
                .prepareCall("{CALL TOP_MONTH_MOVIE_COUNT(?)}");
        cs.setInt(1, year);
        ResultSet rs = cs.executeQuery();
        return getSingleResult(rs, "movieMonth", "total_movies");
    }

    /**
     * Obtém os atores mais votados num determinado ano.
     */
    public static String topVotedActors(int num, int year) throws Exception {
        CallableStatement cs = Database.getConnection()
                .prepareCall("{CALL TOP_VOTED_ACTORS(?,?)}");
        cs.setInt(1, num);
        cs.setInt(2, year);
        ResultSet rs = cs.executeQuery();
        return buildList(rs, "actorId", "actorName", "total_votos");
    }

    /**
     * Obtém os filmes com maior número de atores de um determinado género.
     */
    public static String topMoviesWithMoreGender(int num, int year, String gender) throws Exception {
        CallableStatement cs = Database.getConnection()
                .prepareCall("{CALL TOP_MOVIES_WITH_MORE_GENDER(?,?,?)}");
        cs.setInt(1, num);
        cs.setInt(2, year);
        cs.setString(3, gender);
        ResultSet rs = cs.executeQuery();
        return buildList(rs, "movieId", "movieName", "total_atores_genero");
    }

    /**
     * Obtém os filmes com maior desequilíbrio de género.
     */
    public static String topMoviesWithGenderBias(int num, int year) throws Exception {
        CallableStatement cs = Database.getConnection()
                .prepareCall("{CALL TOP_MOVIES_WITH_GENDER_BIAS(?,?)}");
        cs.setInt(1, num);
        cs.setInt(2, year);
        ResultSet rs = cs.executeQuery();
        return buildList(rs, "movieId", "movieName", "gender_bias_percent");
    }

    /**
     * Constrói uma lista formatada a partir de um ResultSet.
     */
    private static String buildList(ResultSet rs, String... cols) throws Exception {
        StringBuilder sb = new StringBuilder();
        while (rs.next()) {
            for (String c : cols) {
                sb.append(rs.getString(c)).append(" | ");
            }
            sb.append("\n");
        }
        return sb.length() == 0 ? "Sem resultados." : sb.toString();
    }
}
