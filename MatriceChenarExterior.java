package Acasa;
import java.util.Scanner;
public class MatriceChenarExterior {
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Introdu numar de linii: ");
	        int m = sc.nextInt();
	        System.out.print("Introdu numar de coloane: ");
	        int n = sc.nextInt();

	        int[][] a = new int[m][n];

	        System.out.println("Introdu elementele matricei:");
	        for (int i = 0; i < m; i++) {
	            for (int j = 0; j < n; j++) {
	                a[i][j] = sc.nextInt();
	            }
	        }

	        System.out.println("Elementele din chenarul exterior:");
	        
	        for (int j=0; j<=n-1; j++) {
	        		System.out.print(a[0][j] + " ");
	        }
	        for( int i=1; i <= m-2; i++) {
	        		System.out.print( a[i][n-1] + " ");
	        }
	        if(m>1) {
	        		for (int j=n-1; j>=0; j--) {
	        		System.out.print(a[m-1][j] + " ");
	        	     }
	        }
	        if(n>1) {
	        		for(int i=m-2; i>=1; i--) {
	        			System.out.print(a[i][0] + " ");
	        		}
	        }
	        System.out.println();
	 }
}
