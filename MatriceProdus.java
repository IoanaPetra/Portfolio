package Acasa;
import java.util.Scanner;
public class MatriceProdus {
	public static void main (String [] args) {
		Scanner sc = new Scanner (System.in);
		System.out.print("Introdu numar de linii: ");
		int m= sc.nextInt();
		System.out.print("Introdu numar de coloane: ");
		int n= sc.nextInt();
		
		int [][] a= new int [m][n];
		long p=1;  //int sau long sau long long
		 for (int i=0; i<=m-1; i++) {
			 for(int j=0; j<=n-1; j++) {
				 a[i][j]=sc.nextInt();
				 if(a[i][j] != 0) {
					 p=p*a[i][j];
				 }
			 }
		 }
		 System.out.println("Produsul numerelor nenule: " + p);
	}
}
