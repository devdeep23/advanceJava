import java.util.*;
import java.util.stream.*;

class MStudent {
    String name;
    int attendance;
    public MStudent(String name, int attendance) { this.name = name; this.attendance = attendance; }
    public String getName() { return name; }
    public int getAttendance() { return attendance; }
    @Override public String toString() { return name + " (" + attendance + "%)"; }
}

class MEmployee {
    String name;
    double salary;
    public MEmployee(String name, double salary) { this.name = name; this.salary = salary; }
    public String getName() { return name; }
    public double getSalary() { return salary; }
    @Override public String toString() { return name + ": " + salary; }
}

public class MixedStreamTasks {
    public static void main(String[] args) {
        // 1) Attendance > 60%
        List<MStudent> students = Arrays.asList(new MStudent("Hemank", 70), new MStudent("Devansh", 55), new MStudent("Abhishek", 90));
        List<MStudent> passing = students.stream().filter(s -> s.getAttendance() > 60).collect(Collectors.toList());
        System.out.println("1) Attendance > 60%: " + passing);

        // 2) Count numbers > 50
        List<Integer> nums = Arrays.asList(10, 60, 30, 80, 45);
        long count50 = nums.stream().filter(n -> n > 50).count();
        System.out.println("2) Count > 50: " + count50);

        // 3) Even numbers, square and forEach
        System.out.print("3) Even squares: ");
        nums.stream().filter(n -> n % 2 == 0).map(n -> n * n).forEach(n -> System.out.print(n + " "));
        System.out.println();

        // 4) Odd numbers, double, sum
        int sumOddDouble = nums.stream().filter(n -> n % 2 != 0).map(n -> n * 2).reduce(0, Integer::sum);
        System.out.println("4) Sum of doubled odds: " + sumOddDouble);

        // 5) Start with 'A', sort, first 3
        List<String> words = Arrays.asList("Apple", "Ant", "Ape", "Avocado", "Banana");
        System.out.println("5) Top 3 starting with A: " + words.stream().filter(s -> s.startsWith("A")).sorted().limit(3).collect(Collectors.toList()));

        // 6) Remove duplicates, sort descending
        List<Integer> dups = Arrays.asList(5, 2, 8, 2, 5, 1);
        System.out.println("6) Distinct descending: " + dups.stream().distinct().sorted(Comparator.reverseOrder()).collect(Collectors.toList()));

        // 7) Complex integer chain
        List<Integer> complex = Arrays.asList(4, 2, 8, 2, 5, 1, 10);
        List<Integer> squaredEvens = complex.stream().distinct().filter(n -> n % 2 == 0).map(n -> n * n).sorted().collect(Collectors.toList());
        System.out.println("7) Elements: " + squaredEvens);
        System.out.println("   Min: " + squaredEvens.stream().min(Integer::compare).orElse(0));
        System.out.println("   Max: " + squaredEvens.stream().max(Integer::compare).orElse(0));

        // 8) Product of positive numbers
        List<Integer> signed = Arrays.asList(-1, 2, -3, 4, 5);
        int prodPos = signed.stream().filter(n -> n > 0).reduce(1, (a, b) -> a * b);
        System.out.println("8) Product of positive: " + prodPos);

        // 9) Distinct, lowercase, count len > 5
        List<String> mixedWords = Arrays.asList("JAVA", "STREAMS", "JAVA", "PROGRAMMING");
        long countLen5 = mixedWords.stream().distinct().map(String::toLowerCase).filter(s -> s.length() > 5).count();
        System.out.println("9) Count len > 5 (distinct lower): " + countLen5);

        // 10) Sum of squares of distinct even numbers
        int sumSqDistinctEven = complex.stream().distinct().filter(n -> n % 2 == 0).map(n -> n * n).reduce(0, Integer::sum);
        System.out.println("10) Sum squares distinct evens: " + sumSqDistinctEven);

        // 11) All positive?
        boolean allPositive = signed.stream().allMatch(n -> n > 0);
        System.out.println("11) All positive: " + allPositive);

        // 12) Employee: Salary > 50k, Sort Desc, Top 3
        List<MEmployee> emps = Arrays.asList(
            new MEmployee("Ayushman", 75000),
            new MEmployee("Hemank", 45000),
            new MEmployee("Abhishek", 90000),
            new MEmployee("Devansh", 65000)
        );
        List<MEmployee> top3 = emps.stream()
            .filter(e -> e.getSalary() > 50000)
            .sorted(Comparator.comparingDouble(MEmployee::getSalary).reversed())
            .limit(3)
            .collect(Collectors.toList());
        System.out.println("12) Top 3 High Salary Employees: " + top3);
    }
}
