public class ReverseArray {

    // Reverse 1D Array
    static void reverse1D(int arr[]) {
        int start = 0, end = arr.length - 1;
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    // Reverse 2D Array (rotate 90 degrees)
    static void reverse2D(int arr[][]) {
        int n = arr.length;
        // Transpose
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }
        // Reverse each row
        for (int i = 0; i < n; i++) {
            int start = 0, end = n - 1;
            while (start < end) {
                int temp = arr[i][start];
                arr[i][start] = arr[i][end];
                arr[i][end] = temp;
                start++;
                end--;
            }
        }
    }

    static void print1D(int arr[]) {
        for (int num : arr) System.out.print(num + " ");
        System.out.println();
    }

    static void print2D(int arr[][]) {
        for (int[] row : arr) {
            for (int num : row) System.out.print(num + " ");
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int arr1D[] = {1, 2, 3, 4, 5};
        System.out.print("Original 1D Array: ");
        print1D(arr1D);
        reverse1D(arr1D);
        System.out.print("Reversed 1D Array: ");
        print1D(arr1D);

        int arr2D[][] = {{1,2,3},{4,5,6},{7,8,9}};
        System.out.println("Original 2D Array:");
        print2D(arr2D);
        reverse2D(arr2D);
        System.out.println("Reversed 2D Array:");
        print2D(arr2D);
    }
}
