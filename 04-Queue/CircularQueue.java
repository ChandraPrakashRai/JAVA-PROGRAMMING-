import java.util.Arrays;

public class CircularQueue {
    private final int[] items;
    private int front = 0;
    private int rear = -1;
    private int size = 0;

    public CircularQueue(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("Capacity must be positive");
        items = new int[capacity];
    }

    public void enqueue(int value) {
        if (size == items.length) throw new IllegalStateException("Queue is full");
        rear = (rear + 1) % items.length;
        items[rear] = value;
        size++;
    }

    public int dequeue() {
        if (isEmpty()) throw new IllegalStateException("Queue is empty");
        int value = items[front];
        front = (front + 1) % items.length;
        size--;
        return value;
    }

    public int peek() {
        if (isEmpty()) throw new IllegalStateException("Queue is empty");
        return items[front];
    }

    public boolean isEmpty() { return size == 0; }

    public void display() {
        int[] result = new int[size];
        for (int i = 0; i < size; i++) result[i] = items[(front + i) % items.length];
        System.out.println(Arrays.toString(result));
    }

    public static void main(String[] args) {
        CircularQueue queue = new CircularQueue(3);
        queue.enqueue(5);
        queue.enqueue(10);
        queue.enqueue(15);
        queue.display();
        System.out.println("Removed: " + queue.dequeue());
        queue.enqueue(20);
        queue.display();
    }
}
