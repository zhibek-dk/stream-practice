import java.util.*;
import java.util.stream.Collectors;

public class Main {
    static class Student {
        String name, group;
        double gpa;
        Student(String name, String group, double gpa) {
            this.gpa = gpa;
            this.group = group;
            this.name = name;
        }
        public String toString() {
            return name + " [group: " + group + ", gpa: " + gpa + "]";
        }
    }
    public static void main(String[] args) {
        //1
        List<Integer> numbers = Arrays.asList(1, 3, 6, 8, 2, 5, 9, 6, 4, 9, 9, 5, 5, 4, 6);
        System.out.println("Original list of numbers: " + numbers);
        List<Integer> even = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
        System.out.println("Even numbers: " + even);
        //2
        List<String> strings = Arrays.asList("line", "dot", "round", "dark", "drone");
        System.out.println("Original list of strings: " + strings);
        List<String> aUppercase = strings.stream()
                .map(s -> s.toUpperCase())
                .collect(Collectors.toList());
        System.out.println("Uppercase strings: " + aUppercase);
        //3
        List<String> swd = strings.stream()
                .filter(s -> s.startsWith("d"))
                .collect(Collectors.toList());
        System.out.println("Number of strings that start with 'd':" + swd.toArray().length);
        //4
        List<Integer> desOrd = numbers.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
        System.out.println("Numbers in descending order: " + desOrd);
        //5
        int max = numbers.stream()
                .max(Comparator.naturalOrder())
                .orElse(0);
        System.out.println("Maximum: " + max);
        int min = numbers.stream()
                .min(Comparator.naturalOrder())
                .orElse(0);
        System.out.println("Minimum: " + min);
        //6 task
        List<Integer> noDublicate = numbers.stream()
                .distinct()
                .collect(Collectors.toList());
        System.out.println("No dublicate: " + noDublicate);
        //7 task
        String oneCS = strings.stream()
                .collect(Collectors.joining(", "));
        System.out.println(oneCS);
        //8 task
        List<Student> students = List.of(new Student("Alice", "A", 3.6), new Student("Bob", "B", 3.2), new Student("Charlie", "A", 3.9), new Student("Diana", "B", 3.4), new Student("Eve", "A", 3.7), new Student("Frank", "C", 3.8));
        Map<String, List<Student>> studentsByGroup = students.stream()
                .collect(Collectors.groupingBy(s -> s.group));
        studentsByGroup.forEach((group, list) -> {
            System.out.println("Group " + group + ": " + list);
        });
        //9
        double averageGpa = students.stream()
                .mapToDouble(s -> s.gpa)
                .average()
                .orElse(0.0);
        System.out.println("Average GPA: " + averageGpa);
        //10
        List<Student> top3 = students.stream()
                .filter(s -> s.gpa > 3.5)
                .limit(3)
                .collect(Collectors.toList());
        System.out.println("First 3 students with GPA > 3.5: " + top3);
        //11
        long countTop = students.stream()
                .filter(s -> s.gpa > 3.5)
                .count();
        System.out.println("Number of students with GPA > 3.5: " + countTop);
    }
}
