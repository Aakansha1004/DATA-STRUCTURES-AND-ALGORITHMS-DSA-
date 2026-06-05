import java.util.*;

public class ThreeWayMergeSort {

    static void merge3(int[] arr, int left, int mid1, int mid2, int right) {

        int[] temp = new int[right - left + 1];
        int i = left, j = mid1, k = mid2, idx = 0;

        while (i < mid1 && j < mid2 && k <= right) {
            if (arr[i] <= arr[j] && arr[i] <= arr[k]) {
                temp[idx++] = arr[i++];
            } else if (arr[j] <= arr[i] && arr[j] <= arr[k]) {
                temp[idx++] = arr[j++];
            } else {
                temp[idx++] = arr[k++];
            }
        }

        // handle remaining two-way merges
        while (i < mid1 && j < mid2) {
            temp[idx++] = (arr[i] <= arr[j]) ? arr[i++] : arr[j++];
        }
        while (j < mid2 && k <= right) {
            temp[idx++] = (arr[j] <= arr[k]) ? arr[j++] : arr[k++];
        }
        while (i < mid1 && k <= right) {
            temp[idx++] = (arr[i] <= arr[k]) ? arr[i++] : arr[k++];
        }

        while (i < mid1)  temp[idx++] = arr[i++];
        while (j < mid2)  temp[idx++] = arr[j++];
        while (k <= right) temp[idx++] = arr[k++];

        for (int x = 0; x < temp.length; x++)
            arr[left + x] = temp[x];
    }

    static void threeWaySort(int[] arr, int left, int right) {
        if (right - left < 2) {
            // base case: sort 2 elements manually
            if (right > left && arr[left] > arr[right]) {
                int tmp = arr[left];
                arr[left] = arr[right];
                arr[right] = tmp;
            }
            return;
        }

        int step = (right - left + 1) / 3;
        int mid1 = left + step;
        int mid2 = left + 2 * step;

        threeWaySort(arr, left, mid1 - 1);
        threeWaySort(arr, mid1, mid2 - 1);
        threeWaySort(arr, mid2, right);

        merge3(arr, left, mid1, mid2, right);
    }

    public static void main(String[] args) {
        int[] arr = {45, 12, 78, 3, 56, 34, 90, 23};

        System.out.println("Original: " + Arrays.toString(arr));
        threeWaySort(arr, 0, arr.length - 1);
        System.out.println("Sorted:  " + Arrays.toString(arr));
    }
}