import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Day10 {
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("Day10.txt");
        long startTime = System.nanoTime();
        System.out.println(problem2(new Scanner(file)));
        long endTime = System.nanoTime();
        System.out.println("Execution time: " + (endTime - startTime) / 1000000 + "ms");
    }

    public static int problem1(Scanner s) {
        throw new UnsupportedOperationException("Not implemented yet.");
    }
    
    public static int problem2(Scanner s) {
        throw new UnsupportedOperationException("Not implemented yet.");
    }
    
}
