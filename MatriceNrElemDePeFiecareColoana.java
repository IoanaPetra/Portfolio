package Acasa;
import java.util.Scanner;
public class MatriceNrElemDePeFiecareColoana {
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
		for (int j=0; j<=n-1; j++) {
			int contor=0;
			for (int i=0; i<=m-1; i++) {
				if(a[i][j]>0) {
					contor = contor + 1;
				}
			}
			System.out.print("\n Numarul de elemente pozitive de pe coloana " + j+ " este: " + contor);
		}
	}
}
