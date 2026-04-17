import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilterPositiveNumbers {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(-10, 5, -2, 8, 15, -1, 0, 20);

        // Filtering positive numbers using Lambda and Stream API
        List<Integer> result = numbers.stream()
                                      .filter(n -> n > 0)
                                      .collect(Collectors.toList());

        System.out.println("Positive numbers: " + result);
    }
}
