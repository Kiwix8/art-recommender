import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Properties;

public class TmdbTest {
    public static void main(String[] args) throws Exception {
        Properties props = new Properties();
        try (InputStream input = TmdbTest.class.getClassLoader().getResourceAsStream("config.properties")) {
            props.load(input);
        }
        String apiKey = props.getProperty("tmdb.api.key");

        String url = "https://api.themoviedb.org/3/movie/popular?api_key=" + apiKey + "&language=fr-FR";

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println(response.body());
    }
}