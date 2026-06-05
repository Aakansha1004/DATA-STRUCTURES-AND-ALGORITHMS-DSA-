public class SparseTranspose {
    // SIMPLE TRANSPOSE of sparse matrix
    public static int[][] simpleTranspose(int[][] sparse) {
        int rows = sparse[0][0];
        int cols = sparse[0][1];
        int n = sparse[0][2];

        int[][] trans = new int[n + 1][3];

        trans[0][0] = cols;
        trans[0][1] = rows;
        trans[0][2] = n;

        int k = 1;

        // For each column
        for (int col = 0; col < cols; col++) {
            for (int i = 1; i <= n; i++) {
                if (sparse[i][1] == col) {
                    trans[k][0] = sparse[i][1];
                    trans[k][1] = sparse[i][0];
                    trans[k][2] = sparse[i][2];
                    k++;
                }
            }
        }

        return trans;
    }

    // FAST TRANSPOSE of sparse matrix
    public static int[][] fastTranspose(int[][] sparse) {
        int rows = sparse[0][0];
        int cols = sparse[0][1];
        int n = sparse[0][2];

        int[][] trans = new int[n + 1][3];
        trans[0][0] = cols;
        trans[0][1] = rows;
        trans[0][2] = n;

        int[] count = new int[cols];
        int[] start = new int[cols];

        // Count number of elements in each column
        for (int i = 1; i <= n; i++)
            count[sparse[i][1]]++;

        // Compute starting positions
        start[0] = 1;
        for (int i = 1; i < cols; i++)
            start[i] = start[i - 1] + count[i - 1];

        // Fill transposed sparse matrix
        for (int i = 1; i <= n; i++) {
            int col = sparse[i][1];
            int pos = start[col];

            trans[pos][0] = sparse[i][1];
            trans[pos][1] = sparse[i][0];
            trans[pos][2] = sparse[i][2];

            start[col]++;
        }

        return trans;
    }

    // Print matrix
    public static void print(int[][] mat) {
        for (int[] row : mat) {
            for (int val : row)
                System.out.print(val + "\t");
            System.out.println();
        }
    }

    public static void main(String[] args) {

        // Example sparse matrix (triplet form)
        int[][] sparse = {
            {3, 3, 3},   // rows, cols, non-zero
            {0, 2, 3},
            {1, 1, 5},
            {2, 0, 9}
        };

        System.out.println("Original Sparse Matrix:");
        print(sparse);

        System.out.println("\nSimple Transpose:");
        print(simpleTranspose(sparse));

        System.out.println("\nFast Transpose:");
        print(fastTranspose(sparse));
    }
}
