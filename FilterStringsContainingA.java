import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilterStringsContainingA {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("Apple", "Banana", "Cherry", "Mango", "Kiwi");

        // Filtering strings containing 'A' (case insensitive)
        List<String> result = words.stream()
                                   .filter(s -> s.toLowerCase().contains("a"))
                                   .collect(Collectors.toList());

        System.out.println("Strings containing 'A': " + result);
    }
}
