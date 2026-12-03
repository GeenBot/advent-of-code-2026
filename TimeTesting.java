import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class TimeTesting {
    public static void main(String[] args) throws FileNotFoundException {
        long time = 0;
        int iterations = 100;
        for (int i = 0; i < iterations; i++) {
            long startTime = System.nanoTime();
            Day3.problem2(new Scanner(new File("Day3test.txt")));
            long endTime = System.nanoTime();
            time += endTime - startTime;
        }
        System.out.println("Average execution time: " + (time / iterations) / 1000000 + "ms");

    }
}
