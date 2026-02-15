package Acasa;
import java.util.Scanner;
public class MatriceRecursivProdElemNenuleDiagPrincipala {
	
		
	    static int produsDiagonal(int[][] a, int i, int n) {
	        if (i == n) {
	            return 1; // caz de baza 
	        }
	        if (a[i][i] != 0) {
	            return a[i][i] * produsDiagonal(a, i + 1, n);
	        } else {
	            return produsDiagonal(a, i + 1, n);
	        }
	    }

	    
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Introdu numarul de linii: ");
	        int n = sc.nextInt();
	        
	        int[][] a = new int[n][n];
	        
	        System.out.println("Introdu elementele matricei:");
	        for (int i = 0; i < n; i++) {
	            for (int j = 0; j < n; j++) {
	                a[i][j] = sc.nextInt();
	            }
	        }
	        
	        int produs = produsDiagonal(a, 0, n);
	        System.out.println("Produsul elementelor nenule de pe diagonala principala este: " + produs);
	    }
	}

