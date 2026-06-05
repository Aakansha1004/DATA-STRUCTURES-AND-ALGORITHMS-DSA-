import java.util.Scanner;

public class QuickSort {

    // QS(array, st, end)
    static void quickSort(int[] arr, int st, int end) {
        if (st < end) {
            int p = partition(arr, st, end);

            // QS(array, st, p-1)
            quickSort(arr, st, p - 1);

            // QS(array, p+1, end)
            quickSort(arr, p + 1, end);
        }
    }

    // partition(array, st, end)
    static int partition(int[] arr, int st, int end) {
        int pivot = arr[end];   // taking last element as pivot
        int i = st - 1;

        for (int j = st; j < end; j++) {
            if (arr[j] <= pivot) {
                i++;
                // swap arr[i] and arr[j]
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // place pivot at correct position
        int temp = arr[i + 1];
        arr[i + 1] = arr[end];
        arr[end] = temp;

        return i + 1; // pivot index p
    }

    // main function
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        quickSort(arr, 0, n - 1);

        System.out.println("Sorted array:");
        for (int x : arr) {
            System.out.print(x + " ");
        }
    }
}
