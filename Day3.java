import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Day3 {
    public static int length = 141;

    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("Day3.txt");
        long startTime = System.nanoTime();
        System.out.println(problem2(new Scanner(file)));
        long endTime = System.nanoTime();
        System.out.println("Execution time: " + (endTime - startTime) / 1000000 + "ms");
    }

    // Reads in a file with a map of # and . characters that is 141 x 141.
    // Returns the number of squares with all four corners as # characters,
    // such that the sides of the square are parallel to the sides of the map.
    // 270 correct.
    public static int problem1(Scanner s) {
        int[][] map = new int[length][length];
        for (int i = 0; i < length; i++) {
            char[] line = s.nextLine().toCharArray();
            for (int j = 0; j < length; j++) {
                if (line[j] == '#') {
                    map[i][j] = 1;
                } else {
                    map[i][j] = 0;
                }
            }
        }
        int count = 0;
        for (int i = 0; i < length; i++) {
            for (int j = 0; j < length; j++) {
                if (map[i][j] == 1) {
                    for (int k = j + 1; k < length; k++) {
                        if (map[i][k] == 1 && i + k - j < length && map[i + k - j][j] == 1 && i + k - j < length
                                && map[i + k - j][k] == 1) {
                            count++;
                        }
                    }
                }
            }
            System.out.println();
        }
        return count;
    }
    
    // Reads in a file with a map of # and . characters that is 141 x 141.
    // Returns the number of squares with all four corners as # characters,
    // such that the sides of the square need not be parallel to the sides of the map.
    // 284 too low.
    // 551 too low.
    // 1091 too high.
    // 821 correct.
    public static int problem2(Scanner s) {
        boolean[][] map = new boolean[length][length];
        for (int i = 0; i < length; i++) {
            char[] line = s.nextLine().toCharArray();
            for (int j = 0; j < length; j++) {
                if (line[j] == '#') {
                    map[i][j] = true;
                } else {
                    map[i][j] = false;
                }
            }
        }
        int count = 0;
        int negativeCount = 0;
        for (int height = 0; height <= length - 1; height++) {
            for (int width = 0; width <= length - 1; width++) {
                if (map[height][width]) {
                    for (int back = 0; back <= width; back++) {
                        if (height + back == length)
                            break;
                        for (int down = 0; down < length - height; down++) {
                            if (back == 0 && down == 0)
                                continue;
                            if (height + down + back == length || width - back + down == length
                                    || width + down == length)
                                break;

                            if (map[height + down][width - back] &&
                                    map[height + down + back][width - back + down] &&
                                    map[height + back][width + down]) {
                                count++;
                                if (back == 0 || down == 0) {
                                    negativeCount++;
                                }
                            }
                        }
                    }
                }
            }
        }
        negativeCount /= 2;
        return count - negativeCount;
    }
    
}
