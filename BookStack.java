public class BookStack {

    private BookNode[] stack;
    private int top;

    public BookStack(int size) {
        stack = new BookNode[size];
        top = -1;
    }

    public void push(BookNode b) {
        if (top < stack.length - 1) {
            stack[++top] = b;
        }
    }

    public BookNode pop() {
        if (top == -1)
            return null;
        return stack[top--];
    }
}