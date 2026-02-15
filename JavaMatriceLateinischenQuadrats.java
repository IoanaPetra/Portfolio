package Acasa;
import java.util.Scanner;
public class JavaMatriceLateinischenQuadrats {

    static int n = 4;

    public static boolean estePatratLatin(int[][] a) {
        // verificare randuri
        for (int i = 0; i < n; i++) {
            for (int x = 1; x <= n; x++) {
                int cnt = 0;

                for (int j = 0; j < n; j++) {
                    if (a[i][j] == x)
                        cnt++;
                }
                if (cnt != 1)
                    return false;
            }
        }
        // verificare coloane
        for (int j = 0; j < n; j++) {
            for (int x = 1; x <= n; x++) {
                int cnt = 0;

                for (int i = 0; i < n; i++) {
                    if (a[i][j] == x)
                        cnt++;
                }
                if (cnt != 1)
                    return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] a = new int[n][n];

        System.out.println("Introduceti matricea 4x4:");

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                a[i][j] = sc.nextInt();

        if (estePatratLatin(a))
            System.out.println("Matricea este patrat latin.");
        else
            System.out.println("Matricea NU este patrat latin.");
    }
}
