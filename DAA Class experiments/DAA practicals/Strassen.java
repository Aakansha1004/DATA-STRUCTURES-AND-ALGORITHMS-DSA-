public class Strassen {
 
    static int[][] add(int[][] A, int[][] B, int n) {
        int[][] C = new int[n][n];
        for (int i=0;i<n;i++) for (int j=0;j<n;j++) C[i][j]=A[i][j]+B[i][j];
        return C;
    }
    static int[][] sub(int[][] A, int[][] B, int n) {
        int[][] C = new int[n][n];
        for (int i=0;i<n;i++) for (int j=0;j<n;j++) C[i][j]=A[i][j]-B[i][j];
        return C;
    }
 
    static int[][] strassen(int[][] A, int[][] B, int n) {
        if (n == 1) return new int[][]{{A[0][0]*B[0][0]}};
        int h = n/2;
        int[][] A11=new int[h][h],A12=new int[h][h],A21=new int[h][h],A22=new int[h][h];
        int[][] B11=new int[h][h],B12=new int[h][h],B21=new int[h][h],B22=new int[h][h];
        for(int i=0;i<h;i++) for(int j=0;j<h;j++){
            A11[i][j]=A[i][j];   A12[i][j]=A[i][j+h];
            A21[i][j]=A[i+h][j]; A22[i][j]=A[i+h][j+h];
            B11[i][j]=B[i][j];   B12[i][j]=B[i][j+h];
            B21[i][j]=B[i+h][j]; B22[i][j]=B[i+h][j+h];
        }
        int[][] M1=strassen(add(A11,A22,h),add(B11,B22,h),h);
        int[][] M2=strassen(add(A21,A22,h),B11,h);
        int[][] M3=strassen(A11,sub(B12,B22,h),h);
        int[][] M4=strassen(A22,sub(B21,B11,h),h);
        int[][] M5=strassen(add(A11,A12,h),B22,h);
        int[][] M6=strassen(sub(A21,A11,h),add(B11,B12,h),h);
        int[][] M7=strassen(sub(A12,A22,h),add(B21,B22,h),h);
        int[][] C = new int[n][n];
        for(int i=0;i<h;i++) for(int j=0;j<h;j++){
            C[i][j]     = M1[i][j]+M4[i][j]-M5[i][j]+M7[i][j];
            C[i][j+h]   = M3[i][j]+M5[i][j];
            C[i+h][j]   = M2[i][j]+M4[i][j];
            C[i+h][j+h] = M1[i][j]-M2[i][j]+M3[i][j]+M6[i][j];
        }
        return C;
    }
 
    public static void main(String[] args) {
        int[][] A = {{1,2},{3,4}};
        int[][] B = {{5,6},{7,8}};
        int[][] R = strassen(A, B, 2);
        System.out.println("Result:");
        for (int[] row : R) {
            for (int x : row) System.out.print(x + "\t");
            System.out.println();
        }
    }
}
