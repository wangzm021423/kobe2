import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class BracketBalanceChecker {
    private static final Map<Character, Character> BRACKET_MAP = new HashMap<>();

    static {
        BRACKET_MAP.put(')', '(');
        BRACKET_MAP.put(']', '[');
        BRACKET_MAP.put('}', '{');
    }

    public static boolean isBracketBalanced(String input) {
        Deque<Character> stack = new ArrayDeque<>(); // 用ArrayDeque实现栈


        for (char c : input.toCharArray()) {
            if (BRACKET_MAP.containsValue(c)) {
                stack.push(c);
            }
            else if (BRACKET_MAP.containsKey(c)) {
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if (top != BRACKET_MAP.get(c)) {
                    return false;
                }
            }

        }

        return stack.isEmpty();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string of parentheses: ");
        String input = scanner.nextLine();

        if (isBracketBalanced(input)) {
            System.out.println("The parentheses are balanced and paired!");
        } else {
            System.out.println("The parentheses are NOT balanced or paired!");
        }

        scanner.close();
    }
}
