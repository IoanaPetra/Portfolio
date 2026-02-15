package Acasa;
import java.util.Scanner;
public class MatriceMinDeasupraAmbelorDiag {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Citim dimensiunea matricei
        System.out.print("Introdu numar de linii: ");
        int n = sc.nextInt();
        int[][] a = new int[n][n];

        // 2. Citim elementele matricei
        System.out.println("Introdu elementele matricei:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        int min = 1000000000;
        boolean gasit = false;

        // 4. Parcurgem matricea si selectam zona deasupra ambelor diagonale
        for (int i = 0; i < n; i++) {
            for (int j=i+1; j<n-i-1; j++) { 
                if (a[i][j] < min) {
                    min = a[i][j];
                    gasit = true;
                }
            }
        }
        if (gasit) {
            System.out.println("Minimul elementelor din zona deasupra ambelor diagonale: " + min);
        } else {
            System.out.println("Zona nu contine elemente.");
        }
    }
}
