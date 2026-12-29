package exercise01;

import java.util.Arrays;

public class MergeSort {

    public static void mergeSort(int[] a,
                                 int low, int high) {

        if (low < high) {

            int mid = (low + high) / 2;

            mergeSort(a, low, mid);

            mergeSort(a, mid + 1, high);

            merge(a, low, mid, high);
        }
    }

    public static void merge(int[] a, int low,
                             int mid, int high) {

        int[] temp = new int[high - low + 1];

        int i = low;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= high) {

            if (a[i] <= a[j]) {
                temp[k++] = a[i++];
            } else {
                temp[k++] = a[j++];
            }
        }

        while (i <= mid) {
            temp[k++] = a[i++];
        }

        while (j <= high) {
            temp[k++] = a[j++];
        }

        System.arraycopy(temp, 0, a, low, temp.length);
    }

    public static void main(String[] args) {

        int[] numbers = {38, 27, 43, 3, 9, 82, 10};

        System.out.println("Before: "
                + Arrays.toString(numbers));

        mergeSort(numbers, 0, numbers.length - 1);

        System.out.println("After: "
                + Arrays.toString(numbers));
    }
}