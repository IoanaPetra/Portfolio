package Acasa;
import java.util.Scanner;
public class MatriceInterschimbareColoaneUltimaLinieDescrescatoare {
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
				 for (int j = 0; j <= n-2; j++) {
			            for (int k =j+1; k <= n-1 ; k++) {
			                if (a[m-1][j] < a[m-1][k]) {
			                    // schimbăm liniile i și k
			                    for (int i = 0; i < m; i++) {
			                        int aux = a[i][j];
			                        a[i][j] = a[i][k];
			                        a[i][k] = aux;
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


