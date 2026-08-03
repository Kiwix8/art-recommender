import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.Properties;

public class TmdbTest {
    public static void main(String[] args) throws Exception {
        Properties props = new Properties();
        try (InputStream input = TmdbTest.class.getClassLoader().getResourceAsStream("config.properties")) {
            props.load(input);
        }
        String apiKey = props.getProperty("tmdb.api.key");

        HttpClient client = HttpClient.newHttpClient();
        ObjectMapper mapper = new ObjectMapper();

        DatabaseManager db = new DatabaseManager();
        db.createTable();

        int totalPages = 500;
        int totalInserted = 0;

        for (int page = 1; page <= totalPages; page++) {
            String url = "https://api.themoviedb.org/3/movie/popular?api_key=" + apiKey
                    + "&language=fr-FR&page=" + page;

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            TmdbResponse tmdbResponse = mapper.readValue(response.body(), TmdbResponse.class);
            List<Movie> movies = tmdbResponse.getResults();

            for (Movie movie : movies) {
                db.insertMovie(movie);
                totalInserted++;
            }

            System.out.println("Page " + page + " insérée");
            Thread.sleep(50);
        }

        System.out.println("Fini, " + totalInserted + " films insérés en tout.");
    }
}