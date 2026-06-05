public class MatrixOperations {
    public static void main(String[] args) {
        int A[][] = {{1, 2, 3}, {4, 5, 6}};
        int B[][] = {{7, 8, 9}, {1, 2, 3}};
        
        int rows = A.length, cols = A[0].length;

        // Addition & Subtraction
        int sum[][] = new int[rows][cols];
        int diff[][] = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                sum[i][j] = A[i][j] + B[i][j];
                diff[i][j] = A[i][j] - B[i][j];
            }
        }

        System.out.println("Matrix Addition:");
        printMatrix(sum);

        System.out.println("Matrix Subtraction:");
        printMatrix(diff);

        // Multiplication (A[2x3] * C[3x2])
        int C[][] = {{1, 2}, {3, 4}, {5, 6}};
        int mul[][] = new int[A.length][C[0].length];

        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < C[0].length; j++) {
                for (int k = 0; k < A[0].length; k++) {
                    mul[i][j] += A[i][k] * C[k][j];
                }
            }
        }

        System.out.println("Matrix Multiplication:");
        printMatrix(mul);
    }

    static void printMatrix(int[][] M) {
        for (int[] row : M) {
            for (int val : row) System.out.print(val + " ");
            System.out.println();
        }
    }
}
