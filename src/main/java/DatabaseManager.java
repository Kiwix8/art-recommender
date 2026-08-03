import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {
    private static final String URL = "jdbc:sqlite:movies.db";

    // Ouvre une connexion à la base
    public Connection connect() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    // Crée la table si elle n'existe pas déjà
    public void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS movies ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "title TEXT UNIQUE,"
                + "overview TEXT,"
                + "genre TEXT,"
                + "vote_average REAL,"
                + "release_date TEXT"
                + ");";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Table 'movies' prête.");
        } catch (SQLException e) {
            System.out.println("Erreur lors de la création de la table : " + e.getMessage());
        }
    }

    // Insère un film dans la base
    public void insertMovie(Movie movie) {
        String sql = "INSERT OR IGNORE INTO movies(title, overview, genre, vote_average, release_date) VALUES(?, ?, ?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, movie.getTitle());
            pstmt.setString(2, movie.getOverview());
            pstmt.setString(3, movie.getGenre());
            pstmt.setDouble(4, movie.getVote_average());
            pstmt.setString(5, movie.getRelease_date());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erreur lors de l'insertion : " + e.getMessage());
        }
    }

    public List<Movie> getAllMovies() {
        List<Movie> movies = new ArrayList<>();
        String sql = "SELECT title, overview, genre, vote_average, release_date FROM movies";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Movie movie = new Movie(
                        rs.getString("title"),
                        rs.getString("overview"),
                        rs.getString("genre"),
                        rs.getDouble("vote_average"),
                        rs.getString("release_date")
                );
                movies.add(movie);
            }

        } catch (SQLException e) {
            System.out.println("Erreur lors de la lecture des films : " + e.getMessage());
        }

        return movies;
    }
}