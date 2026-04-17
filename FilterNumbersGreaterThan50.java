import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilterNumbersGreaterThan50 {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10, 55, 30, 89, 45, 102, 7);

        // Filtering numbers jo 20 sae  bade thae
        List<Integer> filteredNumbers = numbers.stream()
                                               .filter(n -> n > 50)
                                               .collect(Collectors.toList());

        System.out.println("Numbers greater than 50: " + filteredNumbers);
    }
}
