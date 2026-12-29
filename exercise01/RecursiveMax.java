package exercise01;

public class RecursiveMax {

    public static int recursiveMax(int[] a, int low,
                                   int high) {

        if (low == high) {
            return a[low];
        }

        int mid = low + (high - low) / 2;

        int leftMax = recursiveMax(a, low, mid);

        int rightMax = recursiveMax(a, mid + 1, high);

        if (leftMax > rightMax) {
            return leftMax;
        } else {
            return rightMax;
        }
    }

    public static void main(String[] args) {

        int[] numbers = {12, 45, 7, 90, 23, 15, 8, 30};

        int result = recursiveMax(
                numbers, 0, numbers.length - 1
        );

        System.out.println("Maximum: " + result);
    }
}