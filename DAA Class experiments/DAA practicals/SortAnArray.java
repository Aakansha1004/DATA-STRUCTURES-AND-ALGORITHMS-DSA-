import java.util.Arrays;
 
public class SortAnArray {
 
    static void heapify(int[] nums, int n, int i) {
        int largest = i, l = 2*i+1, r = 2*i+2;
        if (l < n && nums[l] > nums[largest]) largest = l;
        if (r < n && nums[r] > nums[largest]) largest = r;
        if (largest != i) {
            int tmp = nums[i]; nums[i] = nums[largest]; nums[largest] = tmp;
            heapify(nums, n, largest);
        }
    }
 
    static int[] sortArray(int[] nums) {
        int n = nums.length;
        for (int i = n/2-1; i >= 0; i--) heapify(nums, n, i);
        for (int i = n-1; i > 0; i--) {
            int tmp = nums[0]; nums[0] = nums[i]; nums[i] = tmp;
            heapify(nums, i, 0);
        }
        return nums;
    }
 
    public static void main(String[] args) {
        int[] nums = {5, 2, 3, 1};
        System.out.print("Sorted: ");
        for (int x : sortArray(nums)) System.out.print(x + " ");
    }
}