public class LargestSmallest {
    public static void main(String[] args) {
        // 1D Array
        int arr1D[] = {10, 25, 3, 99, -5};
        int max1D = arr1D[0], min1D = arr1D[0];

        for (int val : arr1D) {
            if (val > max1D) max1D = val;
            if (val < min1D) min1D = val;
        }
        System.out.println("1D Array -> Largest: " + max1D + ", Smallest: " + min1D);

        // 2D Array
        int arr2D[][] = {
            {2, 5, 8},
            {9, 1, -4},
            {6, 7, 3}
        };
        int max2D = arr2D[0][0], min2D = arr2D[0][0];
        for (int i = 0; i < arr2D.length; i++) {
            for (int j = 0; j < arr2D[i].length; j++) {
                if (arr2D[i][j] > max2D) max2D = arr2D[i][j];
                if (arr2D[i][j] < min2D) min2D = arr2D[i][j];
            }
        }
        System.out.println("2D Array -> Largest: " + max2D + ", Smallest: " + min2D);
    }
}
