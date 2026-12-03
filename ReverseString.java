import java.util.ArrayDeque;
import java.util.Scanner;

/**
 * Tutorial 6 - Q16(b): Reversed string using a stack
 * Example: JAVA -> AVAJ
 */
public class ReverseString {

    public static String reverse(String text) {
        ArrayDeque<Character> stack = new ArrayDeque<>();

        // Push every character into the stack
        for (char ch : text.toCharArray()) {
            stack.push(ch);
        }

        // Pop every character: they come out in reverse order
        StringBuilder result = new StringBuilder();
        while (!stack.isEmpty()) {
            result.append(stack.pop());
        }
        return result.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        System.out.println("Reversed string: " + reverse(input));
        sc.close();
    }
}
