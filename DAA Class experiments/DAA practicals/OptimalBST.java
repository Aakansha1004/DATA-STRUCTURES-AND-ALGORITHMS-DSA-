public class OptimalBST {
 
    static float optimalBST(float[] p, int n) {
        float[][] cost = new float[n+2][n+1];
        float[][] w    = new float[n+2][n+1];
        for (int i = 1; i <= n; i++) {
            cost[i][i] = p[i];
            w[i][i]    = p[i];
        }
        for (int len = 2; len <= n; len++) {
            for (int i = 1; i <= n-len+1; i++) {
                int j = i + len - 1;
                w[i][j] = w[i][j-1] + p[j];
                cost[i][j] = Float.MAX_VALUE;
                for (int r = i; r <= j; r++) {
                    float c = (r > i ? cost[i][r-1] : 0)
                            + (r < j ? cost[r+1][j] : 0)
                            + w[i][j];
                    if (c < cost[i][j]) cost[i][j] = c;
                }
            }
        }
        return cost[1][n];
    }
 
    public static void main(String[] args) {
        float[] p = {0, 0.15f, 0.10f, 0.05f, 0.10f, 0.20f};
        System.out.println("Optimal BST Cost: " + optimalBST(p, 5));
    }
}
 
