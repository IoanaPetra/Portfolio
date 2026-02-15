package Acasa;
import java.util.Scanner;
public class MatriceDiagSecundaraMinElemPoz {
	public static void main (String [] args) {
		Scanner sc = new Scanner( System.in);
		
		System.out.print("Introdu numar de linii: ");
		int n= sc.nextInt();
		int [][] a= new int [n][n];
		
		int min=1000000000;
		boolean gasit = false;
		
		System.out.println("Introdu elementele matricei: ");
		for (int i=0; i<=n-1; i++) {
			for (int j=0; j<=n-1; j++) {
				a[i][j] = sc.nextInt();
			}
		}
		for(int i=0; i<=n-1; i++) {
			if(a[i][n-1-i]>0 && a[i][n-1-i]<min ) {
				min=a[i][n-1-i];
				gasit = true;
			}
		}
		if (gasit) {
            System.out.print("Elementul minim pozitiv de pe diagonala secundara: " + min);
        } else {
            System.out.print("Nu exista elemente pozitive pe diagonala secundara.");
        }
	}
}
