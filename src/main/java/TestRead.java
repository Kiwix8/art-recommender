import java.util.List;

public class TestRead {
    public static void main(String[] args) {
        DatabaseManager db = new DatabaseManager();
        List<Movie> movies = db.getAllMovies();

        System.out.println("Nombre total de films dans la base : " + movies.size());

        // Affiche les 5 premiers films afin de vérifier
        for (int i = 0; i < 5 && i < movies.size(); i++) {
            System.out.println(movies.get(i).getTitle());
        }
    }
}
