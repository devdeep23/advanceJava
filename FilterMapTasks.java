import java.util.*;
import java.util.stream.*;

class FStudent {
    String name;
    public FStudent(String name) { this.name = name; }
    public String getName() { return name; }
}

public class FilterMapTasks {
    public static void main(String[] args) {
        // 1) Extract names of all students using map()
        List<FStudent> students = Arrays.asList(new FStudent("Hemank"), new FStudent("Abhishek"), new FStudent("Devansh"));
        List<String> names = students.stream().map(FStudent::getName).collect(Collectors.toList());
        System.out.println("1) Student Names: " + names);

        // 2) Filter numbers > 50
        List<Integer> nums = Arrays.asList(10, 55, 20, 75, 30, 90);
        List<Integer> greaterThan50 = nums.stream().filter(n -> n > 50).collect(Collectors.toList());
        System.out.println("2) Numbers > 50: " + greaterThan50);

        // 3) Positive numbers > 20
        List<Integer> mixedNums = Arrays.asList(-5, 10, 25, -30, 45, 15);
        List<Integer> posGreater20 = mixedNums.stream().filter(n -> n > 20).collect(Collectors.toList());
        System.out.println("3) Positive > 20: " + posGreater20);

        // 4) Strings starting with 'A'
        List<String> words = Arrays.asList("Apple", "Banana", "Apricot", "Cherry");
        List<String> startsWithA = words.stream().filter(s -> s.startsWith("A")).collect(Collectors.toList());
        System.out.println("4) Starts with A: " + startsWithA);

        // 5) Strings ending with 'A'
        List<String> words2 = Arrays.asList("Banana", "Apple", "Java", "Pizza");
        List<String> endsWithA = words2.stream().filter(s -> s.endsWith("a") || s.endsWith("A")).collect(Collectors.toList());
        System.out.println("5) Ends with A: " + endsWithA);

        // 6) Filter positive numbers
        List<Integer> posNums = mixedNums.stream().filter(n -> n > 0).collect(Collectors.toList());
        System.out.println("6) Positive Numbers: " + posNums);

        // 7) Filter odd numbers
        List<Integer> oddNums = nums.stream().filter(n -> n % 2 != 0).collect(Collectors.toList());
        System.out.println("7) Odd Numbers: " + oddNums);

        // 8) Strings containing 'A'
        List<String> containsA = words.stream().filter(s -> s.toLowerCase().contains("a")).collect(Collectors.toList());
        System.out.println("8) Contains 'A': " + containsA);

        // 9) Strings length > 5
        List<String> longStrings = words.stream().filter(s -> s.length() > 5).collect(Collectors.toList());
        System.out.println("9) Length > 5: " + longStrings);

        // 10) Numbers divisible by 3
        List<Integer> divBy3 = nums.stream().filter(n -> n % 3 == 0).collect(Collectors.toList());
        System.out.println("10) Divisible by 3: " + divBy3);

        // 11) Lowercase to Uppercase
        List<String> lower = Arrays.asList("hello", "world", "java");
        List<String> upper = lower.stream().map(String::toUpperCase).collect(Collectors.toList());
        System.out.println("11) Uppercase: " + upper);

        // 12) Add 10 to each element
        List<Integer> plus10 = nums.stream().map(n -> n + 10).collect(Collectors.toList());
        System.out.println("12) Plus 10: " + plus10);

        // 13) Length of each string
        List<Integer> lengths = words.stream().map(String::length).collect(Collectors.toList());
        System.out.println("13) Lengths: " + lengths);

        // 14) Extract first character
        List<Character> firstChars = words.stream().map(s -> s.charAt(0)).collect(Collectors.toList());
        System.out.println("14) First Characters: " + firstChars);

        // 15) Replace negative with 0
        List<Integer> replacedNegs = mixedNums.stream().map(n -> n < 0 ? 0 : n).collect(Collectors.toList());
        System.out.println("15) Replaced Negatives: " + replacedNegs);

        // 16) Square numbers
        List<Integer> squares = Arrays.asList(1, 2, 3, 4, 5).stream().map(n -> n * n).collect(Collectors.toList());
        System.out.println("16) Squares: " + squares);

        // 17) Double numbers
        List<Integer> doubled = nums.stream().map(n -> n * 2).collect(Collectors.toList());
        System.out.println("17) Doubled: " + doubled);
    }
}
