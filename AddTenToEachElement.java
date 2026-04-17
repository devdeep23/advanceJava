import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class AddTenToEachElement {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

        // Adding 10 to each element using map()
        List<Integer> result = numbers.stream()
                                      .map(n -> n + 10)
                                      .collect(Collectors.toList());

        System.out.println("List after adding 10 to each element: " + result);
    }
}
