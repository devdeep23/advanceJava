import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilterStringsEndWithA {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("Banana", "Apple", "Guava", "Papaya", "Mango", "A");

        // Filtering strings ending with 'A' using Lambda and Stream API
        List<String> result = words.stream()
                                   .filter(s -> s.endsWith("A") || s.endsWith("a"))
                                   .collect(Collectors.toList());

        System.out.println("Strings ending with 'A': " + result);
    }
}
