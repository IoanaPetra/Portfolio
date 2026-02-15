package Acasa;
import java.util.Scanner;
public class MatriceNrDeColoaneDoarCuElemPare {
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
		int nrColoane = 0;
		
		for (int j=0; j<=n-1; j++) {
			boolean toatePare = true;
			
			for (int i=0; i<=m-1; i++) {
				
				if(a[i][j]%2!=0) {
					toatePare = false;
	                 break;
				}
			}
			
			if (toatePare) {
                nrColoane= nrColoane+1;
		}
		System.out.print("Numarul de coloane cu elementel pare este: " + nrColoane);
	}
	}}
