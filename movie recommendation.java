import java.util.*;
import java.util.stream.*;

public class MovieRecommendation {

    // Sample movie titles and genres
    static String[] movies = {
        "Toy Story (1995)",
        "Jumanji (1995)",
        "Grumpier Old Men (1995)",
        "Waiting to Exhale (1995)",
        "Father of the Bride Part II (1995)"
    };

    static String[] genres = {
        "Animation|Children|Comedy",
        "Adventure|Children|Fantasy",
        "Comedy|Romance",
        "Comedy|Drama|Romance",
        "Comedy"
    };

    // Convert genre string to set of genres
    private static Set<String> genreSet(String genreStr) {
        return new HashSet<>(Arrays.asList(genreStr.split("\\|")));
    }

    // Calculate cosine similarity based on genre overlap
    private static double cosineSimilarity(Set<String> g1, Set<String> g2) {
        Set<String> intersection = new HashSet<>(g1);
        intersection.retainAll(g2);
        if (intersection.isEmpty()) return 0;
        double dotProduct = intersection.size();
        double magnitudeG1 = Math.sqrt(g1.size());
        double magnitudeG2 = Math.sqrt(g2.size());
        return dotProduct / (magnitudeG1 * magnitudeG2);
    }

    // Recommend top N similar movies based on genre similarity
    public static List<String> recommend(String movie, int topN) {
        int index = Arrays.asList(movies).indexOf(movie);
        if (index == -1) return Collections.emptyList();

        Set<String> targetGenres = genreSet(genres[index]);
        Map<String, Double> similarities = new HashMap<>();

        for (int i = 0; i < movies.length; i++) {
            if (i != index) {
                Set<String> g = genreSet(genres[i]);
                double sim = cosineSimilarity(targetGenres, g);
                similarities.put(movies[i], sim);
            }
        }

        return similarities.entrySet().stream()
            .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
            .limit(topN)
            .map(Map.Entry::getKey)
            .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        String movie = "Toy Story (1995)";
        List<String> recommended = recommend(movie, 3);
        System.out.println("Movies recommended for \"" + movie + "\":");
        for (String m : recommended) {
            System.out.println("- " + m);
        }
    }
}
