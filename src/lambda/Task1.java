package lambda;
import java.util.Arrays;
import java.util.Random;
import java.util.stream.IntStream;
public class Task1 {
    public static void main(String[] args) {
        int[] array = IntStream.generate(() -> new Random().nextInt(100) + 1)
                .limit(10)
                .toArray();
        System.out.println("Array contents:");
        Arrays.stream(array).forEach(n -> System.out.print(n + " "));
        int max = Arrays.stream(array).max().getAsInt();
        System.out.println("\n\nLargest element: " + max);
        int min = Arrays.stream(array).min().getAsInt();
        System.out.println("Smallest element: " + min);
    }
}