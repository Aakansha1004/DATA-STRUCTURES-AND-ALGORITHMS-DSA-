import java.util.Scanner;

public class ArrayOperations {
    public static void main(String[] args) {
        int[] arr = new int[20];   // bigger array to allow insertions
        int size = 5;
        
        // initial array
        arr[0] = 10;
        arr[1] = 20;
        arr[2] = 30;
        arr[3] = 40;
        arr[4] = 50;

        Scanner sc = new Scanner(System.in);
        // print original array
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        
        // ---- Insertion ----
        System.out.print("Enter position to insert (0-" + size + "): ");
        int pos = sc.nextInt();
        System.out.print("Enter value to insert: ");
        int value = sc.nextInt();

        for (int i = size - 1; i >= pos; i--) {
            arr[i + 1] = arr[i];   // shift right
        }
        arr[pos] = value;
        size++;

        // print after insertion
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        // ---- Deletion ----
        System.out.print("Enter position to delete (0-" + (size - 1) + "): ");
        pos = sc.nextInt();

        for (int i = pos; i < size - 1; i++) {
            arr[i] = arr[i + 1];   // shift left
        }
        size--;

        // print after deletion
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
