public class MatrixMultiplication {
 
    static int[][] multiply(int[][] A, int[][] B, int n) {
        int[][] C = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                for (int k = 0; k < n; k++)
                    C[i][j] += A[i][k] * B[k][j];
        return C;
    }
 
    static void print(int[][] M) {
        for (int[] row : M) {
            for (int x : row) System.out.print(x + "\t");
            System.out.println();
        }
    }
 
    public static void main(String[] args) {
        int[][] A = {{1,2},{3,4}};
        int[][] B = {{5,6},{7,8}};
        System.out.println("Matrix A:"); print(A);
        System.out.println("Matrix B:"); print(B);
        System.out.println("Product C = A x B:");
        print(multiply(A, B, 2));
    }
}
