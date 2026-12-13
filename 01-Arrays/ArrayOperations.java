import java.util.Arrays;

public class ArrayOperations {
    private static int[] values = new int[5];
    private static int size = 0;

    private static void insert(int index, int value) {
        if (size == values.length) {
            values = Arrays.copyOf(values, values.length * 2);
        }
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Invalid insertion index");
        }
        for (int i = size; i > index; i--) {
            values[i] = values[i - 1];
        }
        values[index] = value;
        size++;
    }

    private static void delete(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid deletion index");
        }
        for (int i = index; i < size - 1; i++) {
            values[i] = values[i + 1];
        }
        size--;
    }

    private static int search(int target) {
        for (int i = 0; i < size; i++) {
            if (values[i] == target) return i;
        }
        return -1;
    }

    private static void reverse() {
        for (int left = 0, right = size - 1; left < right; left++, right--) {
            int temp = values[left];
            values[left] = values[right];
            values[right] = temp;
        }
    }

    public static void main(String[] args) {
        insert(0, 10);
        insert(1, 20);
        insert(2, 30);
        insert(1, 15);
        System.out.println("After insertion: " + Arrays.toString(Arrays.copyOf(values, size)));
        System.out.println("Index of 20: " + search(20));
        delete(1);
        reverse();
        System.out.println("After deletion and reverse: " + Arrays.toString(Arrays.copyOf(values, size)));
    }
}
