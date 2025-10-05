package DS;



import java.util.Stack;

public class UndoStack {
    private Stack<String> undoStack = new Stack<>();

    public void pushAction(String action) {
        undoStack.push(action);
    }

    public String undoAction() {
        if (!undoStack.isEmpty()) {
            return "Undo: " + undoStack.pop();
        }
        return "No actions to undo.";
    }

    public boolean isEmpty() {
        return undoStack.isEmpty();
    }
}
