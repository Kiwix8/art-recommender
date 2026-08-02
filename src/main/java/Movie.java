import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Movie {
    // Attributs
    private String title;
    private String overview;
    private String genre;
    private double vote_average;
    private String release_date;

    // Constructeur vide
    public Movie() {
    }

    // Constructeur
    public Movie(String title, String overview, String genre, double vote_average, String release_date) {
        this.title = title;
        this.overview = overview;
        this.genre = genre;
        this.vote_average = vote_average;
        this.release_date = release_date;
    }

    // Getters
    public String getTitle() {
        return title;
    }
    public String getOverview() {
        return overview;
    }
    public String getGenre() {
        return genre;
    }
    public double getVote_average() {
        return vote_average;
    }
    public String getRelease_date() {
        return release_date;
    }
}