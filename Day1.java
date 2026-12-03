import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Day1 {
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("Day1.txt");
        long startTime = System.nanoTime();
        System.out.println(problem2(new Scanner(file)));
        long endTime = System.nanoTime();
        System.out.println("Execution time: " + (endTime - startTime) / 1000000 + "ms");
    }
    // Takes in a scanner that reads a file with an integer on each line. 
    // Returns the product of the three most common integers in the file.
    // 105678238 too high.
    // 57062816 correct.
    public static int problem1(Scanner s) {
        PriorityQueue<Integer[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        Map<Integer, Integer> counts = HashMap.newHashMap(2000);
        while (s.hasNextLine()) {
            String line = s.nextLine();
            int val = Integer.parseInt(line);
            // If the ID is already found in the list, increment the count. Otherwise, add it to the list with a count of 1.
            if (counts.containsKey(val)) {
                counts.put(val, counts.get(val) + 1);
            } else {
                counts.put(val, 1);
            }
            if (counts.get(val) > 5) {
                System.out.println("ID: " + val + ", Count: " + counts.get(val));
            }

            // If the priority queue is not yet full, add the new value. 
            // Otherwise, if the new value has a higher count than the lowest count in the queue, remove the lowest and add the new value.
            if (pq.size() < 3) {
                pq.add(new Integer[] { counts.get(val), val });
            } else if (counts.get(val) > pq.peek()[0] && val != pq.peek()[1]) {
                pq.remove();
                pq.add(new Integer[] { counts.get(val), val });
            }
        }
        // Multiply the values of the top 3 IDs in the priority queue and return the result as a string.
        int val = 1;
        for (int i = 0; i < 3; i++) {
            val *= pq.remove()[1];
        }
        return val;
    }
    
    // Takes in a scanner that reads a file with an integer on each line.
    // Returns the product of the three least common integers in the file.
    // 163021374 correct answer.
    public static int problem2(Scanner s) {
        PriorityQueue<Integer[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        Map<Integer, Integer> counts = HashMap.newHashMap(2000);
        while (s.hasNextLine()) {
            String line = s.nextLine();
            int val = Integer.parseInt(line);
            // If the ID is already found in the list, increment the count. Otherwise, add
            // it to the list with a count of 1.
            if (counts.containsKey(val)) {
                counts.put(val, counts.get(val) + 1);
            } else {
                counts.put(val, 1);
            }

        }

        // Add all the counts to the priority queue.
        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            pq.add(new Integer[] { entry.getValue(), entry.getKey() });
        }
        // Multiply the values of the top 3 IDs in the priority queue and return the
        // result as a string.
        int val = 1;
        for (int i = 0; i < 3; i++) {
            val *= pq.remove()[1];
        }
        return val;
    }
}