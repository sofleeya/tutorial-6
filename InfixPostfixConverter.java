import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Scanner;

/**
 * Tutorial 6 - Q17: Reverse Polish Notation (InfixPostfixConverter)
 * Converts an infix arithmetic expression to postfix (RPN) using a stack.
 */
public class InfixPostfixConverter {

    // Precedence of an operator. Higher number = evaluated first.
    private static int precedence(String op) {
        switch (op) {
            case "+":
            case "-":
                return 1;
            case "*":
            case "/":
                return 2;
            case "^":
                return 3;
            default:
                return -1; // not an operator
        }
    }

    // Split the expression into tokens (operands, operators, brackets).
    // Works with or without spaces between the tokens.
    private static List<String> tokenize(String s) {
        // The sample uses a long dash for minus, so change it to a normal '-'
        s = s.replace('\u2013', '-').replace('\u2014', '-').replace('\u2212', '-');

        List<String> tokens = new ArrayList<>();
        int i = 0;
        while (i < s.length()) {
            char c = s.charAt(i);
            if (Character.isWhitespace(c)) {
                i++;
            } else if (Character.isLetterOrDigit(c) || c == '.') {
                int j = i;
                while (j < s.length()
                        && (Character.isLetterOrDigit(s.charAt(j)) || s.charAt(j) == '.')) {
                    j++;
                }
                tokens.add(s.substring(i, j));
                i = j;
            } else {
                tokens.add(String.valueOf(c));
                i++;
            }
        }
        return tokens;
    }

    public static String toPostfix(String infix) {
        Deque<String> stack = new ArrayDeque<>(); // holds operators and '('
        List<String> output = new ArrayList<>();

        for (String token : tokenize(infix)) {
            if (precedence(token) > 0) {
                // Operator: pop operators that must be done first
                while (!stack.isEmpty() && !stack.peek().equals("(")
                        && (precedence(stack.peek()) > precedence(token)
                        || (precedence(stack.peek()) == precedence(token) && !token.equals("^")))) {
                    output.add(stack.pop());
                }
                stack.push(token);
            } else if (token.equals("(")) {
                stack.push(token);
            } else if (token.equals(")")) {
                while (!stack.isEmpty() && !stack.peek().equals("(")) {
                    output.add(stack.pop());
                }
                if (stack.isEmpty()) {
                    throw new IllegalArgumentException("Mismatched brackets");
                }
                stack.pop(); // remove '('
            } else if (Character.isLetterOrDigit(token.charAt(0)) || token.charAt(0) == '.') {
                output.add(token); // operand goes straight to the output
            } else {
                throw new IllegalArgumentException("Invalid symbol: " + token);
            }
        }

        while (!stack.isEmpty()) {
            String top = stack.pop();
            if (top.equals("(")) {
                throw new IllegalArgumentException("Mismatched brackets");
            }
            output.add(top);
        }
        return String.join(" ", output);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            try {
                System.out.println(toPostfix(line));
            } catch (IllegalArgumentException e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        }
        sc.close();
    }
}
