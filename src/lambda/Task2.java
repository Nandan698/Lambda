package lambda;
import java.util.ArrayList;
public class Task2 {
    public static void main(String[] args) {
        ArrayList<Student> students = StudentReader.readStudents("studentsEN.txt");
        System.out.println("Total students loaded: " + students.size());
        System.out.println("\n=== Students with score 5 ===");
        students.stream()
                .filter(s -> s.getScore() == 5)
                .forEach(s -> System.out.println(s));
        double average = students.stream()
                .mapToInt(s -> s.getScore())
                .average()
                .getAsDouble();
        System.out.println("\n=== Average score of all students ===");
        System.out.printf("%.2f%n", average);
        long count = students.stream()
                .filter(s -> s.getScore() == 5)
                .count();
        System.out.println("\n=== Number of students with score 5 ===");
        System.out.println(count);
    }
}