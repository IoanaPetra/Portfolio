package Acasa;
import java.util.Scanner;
public class MatriceDiagSecDeasupraMaxElem {
	public static void main (String [] args) {
		Scanner sc = new Scanner( System.in);
		
		System.out.print("Introdu numar de linii: ");
		int n= sc.nextInt();
		int [][] a= new int [n][n];
		
		int max=-100000000;
		
		System.out.println("Introdu elementele matricei: ");
		for (int i=0; i<=n-1; i++) {
			for (int j=0; j<=n-1; j++) {
				a[i][j] = sc.nextInt();
			}
		}
		for (int i=0; i<=n-2; i++) {
			for (int j=0; j<=n-2-i; j++) {
				if(a[i][j] > max) {
					max=a[i][j];
				}
			}
		}
		System.out.println("Elementru max de deasupra diagonalei secundare este: "+max);
	}
}
