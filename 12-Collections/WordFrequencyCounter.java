import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

public class WordFrequencyCounter {
    public static Map<String, Integer> countWords(String sentence) {
        Map<String, Integer> frequency = new LinkedHashMap<>();
        if (sentence == null || sentence.isBlank()) return frequency;

        String cleaned = sentence.toLowerCase(Locale.ROOT).replaceAll("[^\\p{L}\\p{N}\\s]", " ");
        for (String word : cleaned.trim().split("\\s+")) {
            if (!word.isEmpty()) frequency.merge(word, 1, Integer::sum);
        }
        return frequency;
    }

    public static void main(String[] args) {
        String sentence = "Java is useful. Java is widely used!";
        countWords(sentence).forEach((word, count) ->
                System.out.println(word + " : " + count));
    }
}
