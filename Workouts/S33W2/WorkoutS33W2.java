// UCAM21L | Session 33 | S33W2
// Multiply two 2x2 matrices, row-major output

public class WorkoutS33W2 {
    public static void main(String[] args) {
        int[][] a = new int[2][2];
        int[][] b = new int[2][2];
        int[][] result = new int[2][2];
        for (int i = 0; i < 4; i++) {
            a[i / 2][i % 2] = Integer.parseInt(args[i]);
            b[i / 2][i % 2] = Integer.parseInt(args[i + 4]);
        }

        for (int row = 0; row < 2; row++) {
            for (int col = 0; col < 2; col++) {
                // Multiply a row of A by a column of B.
                for (int k = 0; k < 2; k++) {
                    result[row][col] += a[row][k] * b[k][col];
                }
                if (row != 0 || col != 0) System.out.print(" ");
                System.out.print(result[row][col]);
            }
        }
        System.out.println();
    }
}
