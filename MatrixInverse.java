import java.io.*;
import java.util.*;

public class MatrixInverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ruta del archivo con la matriz (n seguido de n filas): ");
        String path = sc.nextLine();
        try {
            double[][] A = readMatrixFromFile(path);
            int n = A.length;
            double[][] inv = invert(A);
            if (inv == null) {
                System.out.println("La matriz no es invertible.");
            } else {
                System.out.println("Inversa:");
                for (int i = 0; i < n; i++) {
                    for (int j = 0; j < n; j++) System.out.print(inv[i][j] + " ");
                    System.out.println();
                }
            }
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    static double[][] readMatrixFromFile(String path) throws Exception {
        try (Scanner f = new Scanner(new File(path))) {
            if (!f.hasNextInt()) throw new Exception("El archivo no empieza con tamaño n.");
            int n = f.nextInt();
            double[][] A = new double[n][n];
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (!f.hasNextDouble()) throw new Exception("Datos insuficientes para la matriz.");
                    A[i][j] = f.nextDouble();
                }
            }
            return A;
        }
    }

    static double[][] invert(double[][] a) {
        int n = a.length;
        double[][] aug = new double[n][2*n];
        for (int i = 0; i < n; i++) {
            System.arraycopy(a[i], 0, aug[i], 0, n);
            aug[i][n + i] = 1.0;
        }
        // Gauss-Jordan
        for (int col = 0; col < n; col++) {
            // find pivot
            int pivot = col;
            for (int r = col; r < n; r++) {
                if (Math.abs(aug[r][col]) > Math.abs(aug[pivot][col])) pivot = r;
            }
            if (Math.abs(aug[pivot][col]) < 1e-12) return null; // singular
            // swap
            double[] tmp = aug[col]; aug[col] = aug[pivot]; aug[pivot] = tmp;
            // normalize row
            double val = aug[col][col];
            for (int j = 0; j < 2*n; j++) aug[col][j] /= val;
            // eliminate others
            for (int r = 0; r < n; r++) {
                if (r == col) continue;
                double factor = aug[r][col];
                for (int j = 0; j < 2*n; j++) aug[r][j] -= factor * aug[col][j];
            }
        }
        double[][] inv = new double[n][n];
        for (int i = 0; i < n; i++) System.arraycopy(aug[i], n, inv[i], 0, n);
        return inv;
    }
}
