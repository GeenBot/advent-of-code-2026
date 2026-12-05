import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.Stack;
import java.util.function.IntConsumer;
import java.util.function.IntUnaryOperator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day5 {

    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("Day5.txt");
        long startTime = System.nanoTime();
        System.out.println(problem2(new Scanner(file)));
        long endTime = System.nanoTime();
        System.out.println("Execution time: " + (endTime - startTime) / 1000000 + "ms");
    }

    public static int problem1(Scanner s) {
        String input = s.nextLine();
        List<String> result = new ArrayList<>();
        Matcher matcher = Pattern.compile("\\[(.*?)\\]").matcher(input);

        while (matcher.find()) {
            result.add(matcher.group(1));
        }
        List<IntUnaryOperator> buttons = new ArrayList<>();
        for (String button : result) {
                char[] chars = button.toCharArray();
                switch (chars[0]) {
                    case '/':
                        buttons.add((int prev) -> div(prev, chars[1] - '0'));
                        break;
                    case '*':
                        buttons.add((int prev) -> mult(prev, chars[1] - '0'));
                        break;
                    case 'o':
                        buttons.add((int prev) -> oct(prev));
                        break;
                    case 'b':
                        buttons.add((int prev) -> bksp(prev));
                        break;
                    default:
                        if (chars.length == 1) {
                            buttons.add((int prev) -> apply(prev, chars[0] - '0'));
                        } else {
                            buttons.add((int prev) -> replace(prev, chars[0] - '0', chars[3] - '0'));
                        }
                        break;
                }
        }
        Set<Integer> seen = new HashSet<Integer>();
        List<IntUnaryOperator> currentButtons = new ArrayList<>();
        return problem1(buttons, seen, currentButtons, 0);
    }

    // 21505 correct.
    private static int problem1(List<IntUnaryOperator> buttons, Set<Integer> seen, List<IntUnaryOperator> currentButtons, int prev) {
        if (currentButtons.size() == 3) {
            if (seen.add(prev)) {
                return prev;
            }
            return 0;
        }
        int answer = 0;
        for (IntUnaryOperator button : buttons) {
            int newPrev = prev;
            newPrev = button.applyAsInt(newPrev);
            currentButtons.add(button);
            answer += problem1(buttons, seen, currentButtons, newPrev);
            currentButtons.remove(currentButtons.size() - 1);
        }
        return answer;
    }

    public static int problem2(Scanner s) {
        String input = s.nextLine();
        List<String> result = new ArrayList<>();
        Matcher matcher = Pattern.compile("\\[(.*?)\\]").matcher(input);

        while (matcher.find()) {
            result.add(matcher.group(1));
        }
        List<IntUnaryOperator> buttons = new ArrayList<>();
        for (String button : result) {
                char[] chars = button.toCharArray();
                switch (chars[0]) {
                    case '/':
                        buttons.add((int prev) -> div(prev, chars[1] - '0'));
                        break;
                    case '*':
                        buttons.add((int prev) -> mult(prev, chars[1] - '0'));
                        break;
                    case 'o':
                        buttons.add((int prev) -> oct(prev));
                        break;
                    case 'b':
                        buttons.add((int prev) -> bksp(prev));
                        break;
                    default:
                        if (chars.length == 1) {
                            buttons.add((int prev) -> apply(prev, chars[0] - '0'));
                        } else {
                            buttons.add((int prev) -> replace(prev, chars[0] - '0', chars[3] - '0'));
                        }
                        break;
                }
        }
        Set<Integer> seen = new HashSet<Integer>();
        List<IntUnaryOperator> currentButtons = new ArrayList<>();
        return problem2(buttons, seen, currentButtons, 0);
    }

    //39105514 correct.
    private static int problem2(List<IntUnaryOperator> buttons, Set<Integer> seen, List<IntUnaryOperator> currentButtons, int prev) {
        if (!seen.add(prev)) return 0;
        if (prev > 9999) return 0;
        int answer = prev;
        for (IntUnaryOperator button : buttons) {
            int newPrev = prev;
            newPrev = button.applyAsInt(newPrev);
            currentButtons.add(button);
            answer += problem2(buttons, seen, currentButtons, newPrev);
            currentButtons.remove(currentButtons.size() - 1);
        }
        return answer;
    }
    
    

    private static int apply(int prev, int A) {
        if (prev == 0) {
            return A;
        }
        return prev * 10 + A;
    }
    private static int mult(int prev, int A) {
        return prev * A;
    }

    private static int div(int prev, int A) {
        return prev / A;
    }

    private static int replace(int prev, int A, int B) {
        StringBuilder sb = new StringBuilder(String.valueOf(prev));

        for (int i = 0; i < sb.length(); i++) {
            if (sb.charAt(i) == (char) (A + '0')) {
                sb.setCharAt(i, (char) (B + '0'));
            }
        }

        return Integer.parseInt(sb.toString());
    }

    private static int oct(int prev) {
        Stack<Integer> stack = new Stack<>();
        while (prev > 0) {
            stack.push(prev % 8);
            prev /= 8;
        }
        int result = 0;
        while (!stack.isEmpty()) {
            result = result * 10 + stack.pop();
        }
        return result;
    }

    private static int bksp(int prev) {
        return prev / 10;
    }
    
    
}
