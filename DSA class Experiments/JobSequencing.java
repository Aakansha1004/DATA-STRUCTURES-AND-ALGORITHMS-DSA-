import java.util.Arrays;
 
public class JobSequencing {
 
    public static void main(String[] args) {
        char[]  id       = {'a','b','c','d','e'};
        int[]   deadline = {2, 1, 2, 1, 3};
        int[]   profit   = {100,19,27,25,15};
        int n = id.length;
        Integer[] idx = new Integer[n];
        for(int i=0;i<n;i++) idx[i]=i;
        Arrays.sort(idx,(a,b)->profit[b]-profit[a]);
        int maxD = Arrays.stream(deadline).max().getAsInt();
        int[] slot = new int[maxD+1];
        Arrays.fill(slot,-1);
        int total=0, count=0;
        for(int i : idx){
            for(int t=Math.min(maxD,deadline[i]);t>=1;t--){
                if(slot[t]==-1){
                    slot[t]=i; total+=profit[i]; count++; break;
                }
            }
        }
        System.out.println("Max jobs: " + count + ", Total profit: " + total);
    }
}
