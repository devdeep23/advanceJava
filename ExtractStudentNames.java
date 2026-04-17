import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class Student {
    private String name;
    private int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "'}";
    }
}

public class ExtractStudentNames {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
            new Student("Ayushman", 20),
            new Student("Hemank", 21),
            new Student("Abhishek", 22),
            new Student("Devansh", 20)
        );

        // Extracting names using map()
        List<String> names = students.stream()
                                     .map(Student::getName)
                                     .collect(Collectors.toList());

        System.out.println("Student Names: " + names);
    }
}
