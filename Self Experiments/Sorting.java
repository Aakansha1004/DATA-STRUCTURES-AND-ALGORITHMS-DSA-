  public class Sorting {

    // Bubble Sort Function
    public static void bubbleSort(int arr[]) {
        int n = arr.length;

        for(int i = 0; i < n - 1; i++) {
            for(int j = 0; j < n - i - 1; j++) {
                if(arr[j] > arr[j + 1]) {
                    // swap
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // Selection Sort Function
    public static void selectionSort(int arr[]) {
        int n = arr.length;

        for(int i = 0; i < n - 1; i++) {
            int minIndex = i;

            for(int j = i + 1; j < n; j++) {
                if(arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            // swap
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
    }

    // Print Array Function
    public static void printArray(int arr[]) {
        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String args[]) {

        int arr1[] = {7, 8, 1, 3, 2};
        int arr2[] = {7, 8, 1, 3, 2};

        System.out.println("Original Array:");
        printArray(arr1);

        bubbleSort(arr1);
        System.out.println("After Bubble Sort:");
        printArray(arr1);

        selectionSort(arr2);
        System.out.println("After Selection Sort:");
        printArray(arr2);
    }
}
