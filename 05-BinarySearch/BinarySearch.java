public class BinarySearch {
    // The input array must be sorted in ascending order.
    public static int search(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;

        while (left <= right) {
            int middle = left + (right - left) / 2;
            if (numbers[middle] == target) return middle;
            if (numbers[middle] < target) left = middle + 1;
            else right = middle - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] numbers = {3, 8, 12, 17, 21, 29, 35};
        int target = 21;
        int index = search(numbers, target);
        System.out.println(index >= 0 ? "Found at index " + index : "Not found");
    }
}
