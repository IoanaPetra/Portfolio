package Acasa;
import java.util.Scanner;
public class DivideEtImperaSumaElemMatrice {

    static int[][] A;

    public static int sumaMatrice(int r1, int r2, int m) {
        if (r1 == r2) { // cazul unui singur rând
            int s = 0;
            for (int j = 0; j < m; j++) {
                s += A[r1][j];
            }
            return s;
        }

        int mid = (r1 + r2) / 2;

        return sumaMatrice(r1, mid, m) + sumaMatrice(mid + 1, r2, m);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduceți numărul de linii n: ");
        int n = sc.nextInt();
        System.out.print("Introduceți numărul de coloane m: ");
        int m = sc.nextInt();

        A = new int[n][m];

        System.out.println("Introduceți elementele matricei:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                A[i][j] = sc.nextInt();
            }
        }

        int suma = sumaMatrice(0, n - 1, m);
        System.out.println("Suma elementelor matricei este: " + suma);
    }
}

