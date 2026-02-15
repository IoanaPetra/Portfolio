package Acasa;
import java.util.Scanner;
public class MatriceMaxElem {
	public static void main (String [] args) {
		Scanner sc = new Scanner (System.in);
		
		System.out.print("Introdu numar de linii: ");
		int m= sc.nextInt();
		System.out.print("Introdu numar de coloane: ");
		int n= sc.nextInt();
		
		int [][] a= new int [m][n];
		int max= -100000000;
		
		System.out.print("Introdu elementele matricei: ");
		for (int i=0; i<=m-1; i++) {
			for (int j=0; j<=n-1; j++) {
				a[i][j] = sc.nextInt();
				if(a[i][j]>max) {
					max= a[i][j];
				}
			}
		}
		System.out.println ("Maximul elementelor este: " + max);
	}
}
