import java.util.Arrays;
 
public class FractionalKnapsack {
 
    static double fractionalKnapsack(int[] value, int[] weight, int W) {
        int n = value.length;
        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;
        Arrays.sort(idx, (a, b) ->
            Double.compare((double)value[b]/weight[b], (double)value[a]/weight[a]));
        double total = 0;
        for (int i : idx) {
            if (W >= weight[i]) { total += value[i]; W -= weight[i]; }
            else { total += value[i] * ((double)W / weight[i]); break; }
        }
        return total;
    }
 
    public static void main(String[] args) {
        int[] value  = {60, 100, 120};
        int[] weight = {10,  20,  30};
        System.out.println("Max value: " + fractionalKnapsack(value, weight, 50));
    }
}
 
