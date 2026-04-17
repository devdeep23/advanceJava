import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FirstCharacters {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("Apple", "Banana", "Cherry", "Date");

        // Extracting the first character using map()
        List<Character> firstChars = words.stream()
                                          .map(s -> s.charAt(0))
                                          .collect(Collectors.toList());

        System.out.println("First characters: " + firstChars);
    }
}
