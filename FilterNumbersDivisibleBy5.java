import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilterNumbersDivisibleBy5 {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5, 12, 15, 20, 22, 25, 30, 33);

        // Filtering numbers divisible by 5
        List<Integer> result = numbers.stream()
                                      .filter(n -> n % 5 == 0)
                                      .collect(Collectors.toList());

        System.out.println("Numbers divisible by 5: " + result);
    }
}
