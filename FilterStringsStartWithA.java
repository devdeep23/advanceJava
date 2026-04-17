import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilterStringsStartWithA {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("Apple", "Banana", "Apricot", "Avocado", "Cherry", "Mango");

        // Filtering strings starting with 'A' using Lambda and Stream API
        List<String> result = words.stream()
                                   .filter(s -> s.startsWith("A") || s.startsWith("a"))
                                   .collect(Collectors.toList());

        System.out.println("Strings starting with 'A': " + result);
    }
}
