import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilterPositiveGreater20 {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(-10, 5, 25, 15, 40, -5, 30);

        // Filtering positive numbers > 20
        List<Integer> result = numbers.stream()
                                      .filter(n -> n > 0 && n > 20)
                                      .collect(Collectors.toList());

        System.out.println("Positive numbers greater than 20: " + result);
    }
}
