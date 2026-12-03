import java.util.Scanner;
import java.util.Stack;

/**
 * Tutorial 6 - Q21: My Undo Editor
 * Uses two stacks:
 *   textStack - the words currently in the editor
 *   undoStack - the words that were removed by UNDO
 */
public class UndoEditor {

    private Stack<String> textStack;
    private Stack<String> undoStack;

    public UndoEditor() {
        textStack = new Stack<>();
        undoStack = new Stack<>();
    }

    // Add a word to the editor
    public void addText(String word) {
        textStack.push(word);
    }

    // Remove the last word. Returns the removed word, or null if there is nothing to undo.
    public String undo() {
        if (textStack.isEmpty()) {
            return null;
        }
        String removed = textStack.pop();
        undoStack.push(removed);
        return removed;
    }

    // Show the removed words, in the order they were undone (first undo first)
    public void displayUndoHistory() {
        System.out.println("Undo history:");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < undoStack.size(); i++) {
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(undoStack.get(i));
        }
        System.out.println(sb);
    }

    // Show the words that are left, from the first word to the last word
    public void displayFinalSentence() {
        System.out.println("Final sentence:");
        System.out.println(String.join(" ", textStack));
    }

    public static void main(String[] args) {
        UndoEditor editor = new UndoEditor();
        Scanner sc = new Scanner(System.in);

        while (sc.hasNextLine()) {
            String word = sc.nextLine().trim();
            if (word.isEmpty()) {
                continue;
            }
            if (word.equals("EXIT")) {
                break;
            }
            if (word.equalsIgnoreCase("UNDO")) {
                if (editor.undo() == null) {
                    System.out.println("Nothing to undo.");
                }
            } else {
                editor.addText(word);
            }
        }
        sc.close();

        editor.displayFinalSentence();
        editor.displayUndoHistory();
    }
}
