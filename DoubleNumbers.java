import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class DoubleNumbers {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

        // Doubling each number using map()
        List<Integer> doubled = numbers.stream()
                                       .map(n -> n * 2)
                                       .collect(Collectors.toList());

        System.out.println("Doubled numbers: " + doubled);
    }
}
