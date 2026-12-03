import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Day2 {
    // Takes in a character representing a colour and returns the corresponding integer value.
    // r = 0, o = 1, y = 2, g = 3, b = 4, v = 5
    public static int colour(char c) {
        switch (c) {
            case 'r':
                return 0;
            case 'o':
                return 1;
            case 'y':
                return 2;
            case 'g':
                return 3;
            case 'b':
                return 4;
            case 'v':
                return 5;
            default:
                return -1;
        }
    }

    
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("Day2.txt");
        long startTime = System.nanoTime();
        System.out.println(problem2(new Scanner(file)));
        long endTime = System.nanoTime();
        System.out.println("Execution time: " + (endTime - startTime) / 1000000 + "ms");
    }
    
    // Takes in a scanner that reads a file with a singular line of characters representing colours. 
    // Returns the total distance traveled by a robot that moves between the colours in the order they are read from the file.
    // The robot starts at r and the "path" ahead if r -> o -> y -> g -> b -> v -> r. The distance between each colour is 1.
    // 2418 too low.
    // 3714 correct.
    public static int problem1(Scanner s) {
        int startingPos = 0;
        int distance = 0;
        char[] colours = s.nextLine().toCharArray();
        for (int i = 0; i < colours.length; i++) {
            int nextPos = colour(colours[i]);
            int currentPos = nextPos - startingPos;
            if (currentPos <= 0) {
                currentPos += 6;
            }
            distance += currentPos;
            startingPos = nextPos;
        }
        return distance;
    }
    
    // Takes in a scanner that reads a file with a singular line of characters representing colours.
    // Returns the total distance traveled by a robot that moves between the
    // colours in the order that produces the largest distance traveled.
    // The robot starts at r and the "path" ahead if r -> o -> y -> g -> b -> v ->r. 
    // The distance between each colour is 1.
    // 6097 correct.
    public static int problem2(Scanner s) {
        char[] colours = s.nextLine().toCharArray();
        int[] counts = new int[6];
        for (int i = 0; i < colours.length; i++) {
            counts[colour(colours[i])]++;
        }
        int distance = 0;
        distance += counts[0] * 6;
        int currentPos = 0;
        for (int i = 5; i > 0; i--) {
            if (counts[i] > 0) {
                int diff = i - currentPos;
                if (diff <= 0) {
                    diff += 6;
                }
                distance += diff;
                distance += (counts[i] > 1 ? (counts[i] - 1) * 6 : 0);
                currentPos = i;
            }
        }
        return distance;
    }

}
