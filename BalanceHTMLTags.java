import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Tutorial 6 - Q20: Balance HTML Tags
 * Checks if the tags <p>, <b>, <i> and <u> are balanced using a stack.
 * The whole input is read as one HTML text (it may be split over several lines).
 */
public class BalanceHTMLTags {

    // Matches <p> </p> <b> </b> <i> </i> <u> </u> (spaces inside the tag are allowed)
    private static final Pattern TAG =
            Pattern.compile("<\\s*(/?)\\s*([pbiuPBIU])\\s*>");

    public static boolean isBalanced(String html) {
        Deque<Character> stack = new ArrayDeque<>();
        Matcher m = TAG.matcher(html);

        while (m.find()) {
            boolean closing = m.group(1).equals("/");
            char name = Character.toLowerCase(m.group(2).charAt(0));

            if (!closing) {
                stack.push(name);                  // opening tag: push
            } else {
                if (stack.isEmpty() || stack.pop() != name) {
                    return false;                  // closing tag does not match
                }
            }
        }
        return stack.isEmpty();                    // all tags must be closed
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder text = new StringBuilder();
        while (sc.hasNextLine()) {
            text.append(sc.nextLine()).append(' ');
        }
        sc.close();

        System.out.println(isBalanced(text.toString()) ? "Balance" : "Not balance");
    }
}
