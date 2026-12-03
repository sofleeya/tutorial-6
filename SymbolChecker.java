import java.util.ArrayDeque;
import java.util.Scanner;

/**
 * Tutorial 6 - Q14(c): Balanced symbol checker
 * Reads a string from the user and checks if all opening symbols
 * have matching closing symbols in the correct order.
 */
public class SymbolChecker {

    public static boolean isBalanced(String text) {
        ArrayDeque<Character> stack = new ArrayDeque<>();

        for (char ch : text.toCharArray()) {
            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);
            } else if (ch == ')' || ch == ']' || ch == '}') {
                if (stack.isEmpty()) {
                    return false;
                }
                char open = stack.pop();
                if ((ch == ')' && open != '(')
                        || (ch == ']' && open != '[')
                        || (ch == '}' && open != '{')) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        if (isBalanced(input)) {
            System.out.println("The string is balanced.");
        } else {
            System.out.println("The string is not balanced.");
        }
        sc.close();
    }
}
