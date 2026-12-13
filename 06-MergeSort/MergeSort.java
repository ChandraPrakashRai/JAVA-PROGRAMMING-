import java.util.Arrays;

public class MergeSort {
    public static void sort(int[] values) {
        if (values == null) throw new IllegalArgumentException("Input cannot be null");
        if (values.length < 2) return;
        int[] buffer = new int[values.length];
        sort(values, buffer, 0, values.length - 1);
    }

    private static void sort(int[] values, int[] buffer, int left, int right) {
        if (left >= right) return;
        int middle = left + (right - left) / 2;
        sort(values, buffer, left, middle);
        sort(values, buffer, middle + 1, right);
        merge(values, buffer, left, middle, right);
    }

    private static void merge(int[] values, int[] buffer, int left, int middle, int right) {
        int i = left, j = middle + 1, k = left;
        while (i <= middle && j <= right) {
            buffer[k++] = values[i] <= values[j] ? values[i++] : values[j++];
        }
        while (i <= middle) buffer[k++] = values[i++];
        while (j <= right) buffer[k++] = values[j++];
        for (int index = left; index <= right; index++) values[index] = buffer[index];
    }

    public static void main(String[] args) {
        int[] values = {38, 27, 43, 3, 9, 82, 10};
        sort(values);
        System.out.println(Arrays.toString(values));
    }
}
