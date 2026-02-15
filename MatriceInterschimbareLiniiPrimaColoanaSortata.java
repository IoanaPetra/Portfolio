package Acasa;
import java.util.Scanner;
public class MatriceInterschimbareLiniiPrimaColoanaSortata {
	 public static void main (String [] args) {
		 Scanner sc = new Scanner (System.in);
		 
		 System.out.print("Introdu numar de linii: ");
			int m= sc.nextInt();
			System.out.print("Introdu numar de coloane: ");
			int n= sc.nextInt();
			
			int [][] a= new int [m][n];
			
			System.out.println("Introdu elementele matricei: ");
			for (int i=0; i<=m-1; i++) {
				for (int j=0; j<=n-1; j++) {
					a[i][j] = sc.nextInt();
				}
			}
			 for (int i = 0; i <= m-2; i++) {
		            for (int k =i+1; k <= m-1 ; k++) {
		                if (a[i][0] > a[k][0]) {
		                    // schimbăm liniile i și k
		                    for (int j = 0; j < n; j++) {
		                        int aux = a[i][j];
		                        a[i][j] = a[k][j];
		                        a[k][j] = aux;
		                    }
		                }
		            }
		        }

		        // afișarea matricei ordonate
		        for (int i = 0; i < m; i++) {
		            for (int j = 0; j < n; j++) {
		                System.out.print(a[i][j] + " ");
		            }
		            System.out.println();
		        }
	 }
}
