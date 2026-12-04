import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Day4 {
    public static void main(String[] args) throws IOException {
        File file = new File("Day4.txt");
        long startTime = System.nanoTime();
        System.out.println(problem2(new Scanner(file)));
        long endTime = System.nanoTime();
        System.out.println("Execution time: " + (endTime - startTime) / 1000000 + "ms");
    }

    // 7663 too low.
    // 8131 too low.
    // 8135 correct.
    public static int problem1(Scanner s) {
        int answer = 0;
        
        while (s.hasNextLine()) {
            int divisor = 1;
            char[] chars = s.nextLine().toCharArray();
            while (!checkSame(chars, divisor)) {
                divisor++;
            }
            
            answer += divisor;
            System.out.println(chars);
            System.out.println(divisor + "\n");          
        }
        return answer;
    }

    private static boolean checkSame(char[] chars, int divisor) {
        Set<Character> set = new HashSet<>();
        boolean added = false;
        for (int j = 0; j < divisor; j++) {
            for (int i = 0; i < chars.length / divisor + 1; i++) {
                    if (i * divisor + j >= chars.length) {
                        break;
                    }
                    if (chars[i * divisor + j] == '?') {
                        continue;
                    }
                    if (set.add(chars[i * divisor + j]) && added) {
                        return false;
                    } else {
                        added = true;
                    }
                
            }
            set.clear();
            added = false;
        }
        return true;
    }
    
    // 1782 correct.
    public static int problem2(Scanner s) throws IOException {
        int answer = 0;
        Path filePath = Path.of("Day4.txt");
        List<String> lines = Files.readAllLines(filePath);
        char[] chars = String.join("", lines).toCharArray();
        int divisor = 1;
        while (!checkSame(chars, divisor)) {
            divisor++;
        }
        answer = divisor;      
        return answer;
    }
    
}
