import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilterStringsByLength {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("Apple", "Banana", "Kiwi", "Orange", "Fig","red");
        int lengthThreshold = 4;

        // Filtering strings whose length is greater than lengthThreshold
        List<String> result = words.stream()
                                   .filter(s -> s.length() > lengthThreshold)
                                   .collect(Collectors.toList());

        System.out.println("Strings with length > " + lengthThreshold + ": " + result);
    }
}
