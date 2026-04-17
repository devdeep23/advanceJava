import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ConvertStringsToUpperCase {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("apple", "banana", "cherry");

        // Converting list of strings to uppercase using map()
        List<String> result = words.stream()
                                   .map(String::toUpperCase)
                                   .collect(Collectors.toList());

        System.out.println("Uppercase strings: " + result);
    }
}
