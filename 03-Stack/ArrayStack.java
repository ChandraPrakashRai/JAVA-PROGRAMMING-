import java.util.Arrays;

public class ArrayStack {
    private final int[] items;
    private int top = -1;

    public ArrayStack(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("Capacity must be positive");
        items = new int[capacity];
    }

    public void push(int value) {
        if (top == items.length - 1) throw new IllegalStateException("Stack overflow");
        items[++top] = value;
    }

    public int pop() {
        if (isEmpty()) throw new IllegalStateException("Stack underflow");
        return items[top--];
    }

    public int peek() {
        if (isEmpty()) throw new IllegalStateException("Stack is empty");
        return items[top];
    }

    public boolean isEmpty() { return top == -1; }

    public void display() {
        System.out.println(Arrays.toString(Arrays.copyOf(items, top + 1)));
    }

    public static void main(String[] args) {
        ArrayStack stack = new ArrayStack(5);
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.display();
        System.out.println("Top: " + stack.peek());
        System.out.println("Removed: " + stack.pop());
        stack.display();
    }
}
