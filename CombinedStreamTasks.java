import java.util.*;
import java.util.stream.*;

class CEmployee {
    String name;
    double salary;
    public CEmployee(String name, double salary) { this.name = name; this.salary = salary; }
    public String getName() { return name; }
    public double getSalary() { return salary; }
    @Override public String toString() { return name + " ($" + salary + ")"; }
}

public class CombinedStreamTasks {
    public static void main(String[] args) {
        filterAndMap();
        distinctSkipLimitCount();
        reduceMethods();
    }

    public static void filterAndMap() {
        System.out.println("--- Filter + Map Tasks ---");
        // 1) Filter > 20 and multiply by 3
        List<Integer> nums = Arrays.asList(10, 25, 15, 30, 5);
        List<Integer> task1 = nums.stream().filter(n -> n > 20).map(n -> n * 3).collect(Collectors.toList());
        System.out.println("1) Filter > 20, map * 3: " + task1);

        // 2) Filter length > 4 and convert to uppercase
        List<String> words = Arrays.asList("Java", "Stream", "Code", "Lambda");
        List<String> task2 = words.stream().filter(s -> s.length() > 4).map(String::toUpperCase).collect(Collectors.toList());
        System.out.println("2) Filter length > 4, uppercase: " + task2);

        // 3) Salary > 60,000, names in uppercase
        List<CEmployee> employees = Arrays.asList(new CEmployee("Hemank", 50000), new CEmployee("Abhishek", 70000), new CEmployee("Devansh", 65000));
        List<String> task3 = employees.stream().filter(e -> e.getSalary() > 60000).map(e -> e.getName().toUpperCase()).collect(Collectors.toList());
        System.out.println("3) High salary names: " + task3);
    }

    public static void distinctSkipLimitCount() {
        System.out.println("\n--- Distinct, Skip, Limit, Count Tasks ---");
        // 1) Remove duplicates and print in uppercase
        List<String> names = Arrays.asList("Ayushman", "Hemank", "Ayushman", "Abhishek");
        System.out.print("1) Distinct uppercase: ");
        names.stream().distinct().map(String::toUpperCase).forEach(s -> System.out.print(s + " "));
        System.out.println();

        // 2) First 5 elements
        List<Integer> nums = IntStream.range(1, 11).boxed().collect(Collectors.toList());
        System.out.println("2) First 5 elements: " + nums.stream().limit(5).collect(Collectors.toList()));

        // 3) First 3 strings length > 4
        List<String> longWords = Arrays.asList("Apple", "Kiwi", "Banana", "Orange", "Fig", "Grape");
        System.out.println("3) First 3 strings (len > 4): " + longWords.stream().filter(s -> s.length() > 4).limit(3).collect(Collectors.toList()));

        // 4) Skip first 5 even numbers
        List<Integer> manyNums = IntStream.range(1, 21).boxed().collect(Collectors.toList());
        System.out.println("4) Skip first 5 evens: " + manyNums.stream().filter(n -> n % 2 == 0).skip(5).collect(Collectors.toList()));

        // 5) Count starting with 'A'
        long countA = names.stream().filter(s -> s.startsWith("A")).count();
        System.out.println("5) Count starting with 'A': " + countA);
    }

    public static void reduceMethods() {
        System.out.println("\n--- Reduce Method Tasks ---");
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5);
        
        // 1) Product
        int product = nums.stream().reduce(1, (a, b) -> a * b);
        System.out.println("1) Product: " + product);

        // 2) Max
        Optional<Integer> max = nums.stream().reduce(Integer::max);
        System.out.println("2) Max: " + max.orElse(0));

        // 3) Count (without count())
        int count = nums.stream().map(n -> 1).reduce(0, Integer::sum);
        System.out.println("3) Count (via reduce): " + count);

        // 4) Sum of even numbers
        int sumEven = nums.stream().filter(n -> n % 2 == 0).reduce(0, Integer::sum);
        System.out.println("4) Sum of evens: " + sumEven);

        // 5) Concatenate strings length > 3
        List<String> words = Arrays.asList("Hi", "Java", "Is", "Cool");
        String concat = words.stream().filter(s -> s.length() > 3).reduce("", (a, b) -> a + b);
        System.out.println("5) Concat (len > 3): " + concat);

        // 6) Multiply only odd numbers
        int prodOdd = nums.stream().filter(n -> n % 2 != 0).reduce(1, (a, b) -> a * b);
        System.out.println("6) Product of odds: " + prodOdd);

        // 7) Replace neg with 0 and sum
        List<Integer> mixed = Arrays.asList(-1, 2, -3, 4);
        int sumPos = mixed.stream().map(n -> n < 0 ? 0 : n).reduce(0, Integer::sum);
        System.out.println("7) Sum (neg replaced): " + sumPos);

        // 8) Concatenate all
        String all = words.stream().reduce("", (a, b) -> a + b);
        System.out.println("8) Concatenate all: " + all);

        // 9) Longest string
        String longest = words.stream().reduce("", (a, b) -> a.length() >= b.length() ? a : b);
        System.out.println("9) Longest string: " + longest);
    }
}
