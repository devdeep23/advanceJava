import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ReplaceNegativesWithZero {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(-5, 10, -2, 8, -1, 0, 15);

        // Replacing negative numbers with 0 using map()
        List<Integer> result = numbers.stream()
                                      .map(n -> n < 0 ? 0 : n)
                                      .collect(Collectors.toList());

        System.out.println("List after replacing negatives with 0: " + result);
    }
}
