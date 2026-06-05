import java.util.Arrays;
 
public class ActivitySelection {
 
    public static void main(String[] args) {
        int[] start  = {1,3,0,5,3,5,6,8,8,2,12};
        int[] finish = {4,5,6,7,9,9,10,11,12,14,16};
        int n = start.length;
        Integer[] idx = new Integer[n];
        for (int i=0;i<n;i++) idx[i]=i;
        Arrays.sort(idx, (a,b)->finish[a]-finish[b]);
        System.out.println("Selected activities (start, finish):");
        int lastEnd = -1, count = 0;
        for (int i : idx) {
            if (start[i] >= lastEnd) {
                System.out.println("(" + start[i] + ", " + finish[i] + ")");
                lastEnd = finish[i]; count++;
            }
        }
        System.out.println("Total: " + count);
    }
}
