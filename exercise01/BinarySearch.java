package exercise01;

public class BinarySearch {

    public static int binarySearch(int[] a, int low,
                                   int high, int key) {

        if (low > high) {
            return -1;
        }

        int mid = low + (high - low) / 2;

        if (a[mid] == key) {
            return mid;
        }

        if (key < a[mid]) {
            return binarySearch(a, low, mid - 1, key);
        } else {
            return binarySearch(a, mid + 1, high, key);
        }
    }

    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40, 50, 60, 70};

        int key = 60;

        int result = binarySearch(
                numbers, 0, numbers.length - 1, key
        );

        if (result == -1) {
            System.out.println("Number not found");
        } else {
            System.out.println("Number found");
            System.out.println("Index: " + result);
        }
    }
}