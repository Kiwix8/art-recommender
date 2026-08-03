import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        DatabaseManager db = new DatabaseManager();
        List<Movie> allMovies = db.getAllMovies();

        Scanner scanner = new Scanner(System.in);
        System.out.println("Décris ce que tu aimes (genre, ambiance, thème) :");
        String userInput = scanner.nextLine();

        Recommendation engine = new Recommendation();
        List<Movie> recommendations = engine.recommend(userInput, allMovies, 5);

        System.out.println("\nVoici nos recommandations :");
        for (Movie movie : recommendations) {
            System.out.println("- " + movie.getTitle() + " (Note: " + movie.getVote_average() + ")");
        }
    }
}