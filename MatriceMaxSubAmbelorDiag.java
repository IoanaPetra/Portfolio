package Acasa;
import java.util.Scanner;
public class MatriceMaxSubAmbelorDiag {

		public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	       
	        System.out.print("Introdu numar de linii: ");
	        int n = sc.nextInt();
	        int[][] a = new int[n][n];

	      
	        System.out.println("Introdu elementele matricei:");
	        for (int i = 0; i < n; i++) {
	            for (int j = 0; j < n; j++) {
	                a[i][j] = sc.nextInt();
	            }
	        }

	        int max = -1000000000;
	        boolean gasit = false;

	       
	        for (int i =0; i <n; i++) {
	            for (int j=0; j<n; j++) {
	            	 if (j < i && i > n - 1 - j) { 
	                if (a[i][j] > max) {
	                    max = a[i][j];
	                    gasit = true;
	                }
	            	 }
	            }
	        }
	        if (gasit) {
	            System.out.println("Maximul elementelor din zona de sub ambele diagonale: " + max);
	        } else {
	            System.out.println("Zona nu contine elemente.");
	        }
	    }
	}



