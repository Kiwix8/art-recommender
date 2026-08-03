import java.util.*;

public class Recommendation {

    public List<Movie> recommend(String userInput, List<Movie> allMovies, int topN) {
        Set<String> userWords = new HashSet<>(Arrays.asList(userInput.toLowerCase().split("\\W+")));

        // Association d'un film à un score
        List<Map.Entry<Movie, Integer>> scored = new ArrayList<>();

        for (Movie movie : allMovies) {
            if (movie.getOverview() == null) continue;

            Set<String> movieWords = new HashSet<>(Arrays.asList(movie.getOverview().toLowerCase().split("\\W+")));

            // Compte le nombre de mots en commun
            movieWords.retainAll(userWords);
            int score = movieWords.size();

            if (score > 0) {
                scored.add(Map.entry(movie, score));
            }
        }

        // Trie en fonction du nombre de mot en commun
        scored.sort((a, b) -> b.getValue() - a.getValue());

        // Retourne les meilleurs recommendations
        List<Movie> result = new ArrayList<>();
        for (int i = 0; i < Math.min(topN, scored.size()); i++) {
            result.add(scored.get(i).getKey());
        }

        return result;
    }
}