package Acasa;
import java.util.Scanner;
public class MatriceMinimDePeFiecareLinie {
	public static void main (String [] args) {
		Scanner sc= new Scanner (System.in);
		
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
				for(int i=0; i<=m-1; i++) {
					int mini=1000000000;
					for(int j=0; j<=n-1; j++) {
						if (a[i][j] < mini) {
		                    mini = a[i][j];
		                }
					}
					System.out.print("Minimul de pe linia " +i + " este: ");

					System.out.print( mini + ", " );
				}
	}
}
