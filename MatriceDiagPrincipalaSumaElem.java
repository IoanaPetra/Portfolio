package Acasa;
import java.util.Scanner;
public class MatriceDiagPrincipalaSumaElem {
	 public static void main (String [] args) {
		 Scanner sc = new Scanner (System.in );
		 
		 System.out.print("Introdu numar de linii: ");
			int n= sc.nextInt();
			int [][] a= new int [n][n];
			int suma=0;
			
			System.out.println("Introdu elementele matricei: ");
			for (int i=0; i<=n-1; i++) {
				for (int j=0; j<=n-1; j++) {
					a[i][j] = sc.nextInt();
				}
			}
			
			for(int i=0; i<=n-1; i++) {
				suma=suma+a[i][i];
			}
			System.out.println("Suma elementelor de pe diagonala principala este: " + suma);
	 }
}
