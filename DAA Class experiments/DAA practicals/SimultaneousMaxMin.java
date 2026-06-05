public class SimultaneousMaxMin {
 
    static int[] getMinMax(int[] arr) {
        int n = arr.length;
        int min, max, i;
        if (n % 2 == 0) {
            min = Math.min(arr[0], arr[1]);
            max = Math.max(arr[0], arr[1]);
            i = 2;
        } else {
            min = max = arr[0];
            i = 1;
        }
        while (i < n - 1) {
            if (arr[i] < arr[i+1]) {
                min = Math.min(min, arr[i]);
                max = Math.max(max, arr[i+1]);
            } else {
                min = Math.min(min, arr[i+1]);
                max = Math.max(max, arr[i]);
            }
            i += 2;
        }
        return new int[]{min, max};
    }
 
    public static void main(String[] args) {
        int[] arr = {1000, 11, 445, 1, 330, 3000};
        int[] res = getMinMax(arr);
        System.out.println("Minimum: " + res[0]);
        System.out.println("Maximum: " + res[1]);
    }
}
