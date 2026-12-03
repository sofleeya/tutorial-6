import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

/**
 * Tutorial 6 - Q19: Balance Symbol Checker
 * Checks if the brackets in the input are balanced using a stack.
 * The input must end with a semicolon (;).
 * Brackets checked: ( ) and [ ]  (also { } for extra safety).
 */
public class BalanceSymbolChecker {

    private static boolean matches(char open, char close) {
        return (open == '(' && close == ')')
                || (open == '[' && close == ']')
                || (open == '{' && close == '}');
    }

    public static String check(String line) {
        line = line.trim();

        if (!line.endsWith(";")) {
            return "ERROR: no END OF STRING in the expression";
        }

        Deque<Character> stack = new ArrayDeque<>();

        for (char ch : line.toCharArray()) {
            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);                    // opening symbol: push
            } else if (ch == ')' || ch == ']' || ch == '}') {
                if (stack.isEmpty()) {
                    return "Unbalance";            // nothing to match with
                }
                char open = stack.pop();
                if (!matches(open, ch)) {
                    return "Unbalance";            // wrong type of bracket
                }
            }
            // any other character is ignored
        }

        return stack.isEmpty() ? "Balance" : "Unbalance";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (line.trim().isEmpty()) {
                continue;
            }
            System.out.println(check(line));
        }
        sc.close();
    }
}
