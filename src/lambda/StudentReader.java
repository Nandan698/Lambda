package lambda;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
public class StudentReader {
    public static ArrayList<Student> readStudents(String filename) {
        ArrayList<Student> students = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            boolean firstLine = true;
            while ((line = reader.readLine()) != null) {
                if (firstLine || line.isBlank() || line.startsWith("surname")) {
                    firstLine = false;
                    continue;
                }
                String[] parts = line.split("\t");

                if (parts.length == 3) {
                    String surname = parts[0].trim();
                    String name = parts[1].trim();
                    int score = Integer.parseInt(parts[2].trim());
                    students.add(new Student(name, surname, score));
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        return students;
    }
}