import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

/**
 * Tutorial 6 - Q18: Postfix Machine
 * Evaluates a postfix expression that ends with a semicolon (;) using a stack.
 */
public class PostfixMachine {

    private static final String END_ERROR = "ERROR: no END OF STRING in the expression";

    public static String evaluate(String line) {
        line = line.trim().replace('\u2013', '-').replace('\u2014', '-').replace('\u2212', '-');

        // The expression must end with a semicolon
        if (!line.endsWith(";")) {
            return END_ERROR;
        }
        line = line.substring(0, line.length() - 1).trim(); // remove ';'

        Deque<Integer> stack = new ArrayDeque<>();

        for (String token : line.split("\\s+")) {
            if (token.isEmpty()) {
                continue;
            }
            if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
                if (stack.size() < 2) {
                    return "ERROR: invalid expression";
                }
                int operand2 = stack.pop(); // first popped
                int operand1 = stack.pop(); // second popped
                int result;
                switch (token) {
                    case "+":
                        result = operand1 + operand2;
                        break;
                    case "-":
                        result = operand1 - operand2;
                        break;
                    case "*":
                        result = operand1 * operand2;
                        break;
                    default:
                        if (operand2 == 0) {
                            return "ERROR: division by zero";
                        }
                        result = operand1 / operand2;
                        break;
                }
                stack.push(result);
            } else {
                try {
                    stack.push(Integer.parseInt(token));
                } catch (NumberFormatException e) {
                    return "ERROR: invalid symbol " + token;
                }
            }
        }

        if (stack.size() != 1) {
            return "ERROR: invalid expression";
        }
        return String.valueOf(stack.pop());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (line.trim().isEmpty()) {
                continue;
            }
            System.out.println(evaluate(line));
        }
        sc.close();
    }
}
