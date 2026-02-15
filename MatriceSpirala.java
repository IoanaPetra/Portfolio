package Acasa;
import java.util.Scanner;
public class MatriceSpirala {

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        
	        System.out.print("Introdu numar de linii n: ");
	        int n = sc.nextInt();
	        int[][] a = new int[n][n];

	        
	        System.out.println("Introdu elementele matricei:");
	        for (int i = 0; i < n; i++) {
	            for (int j = 0; j < n; j++) {
	                a[i][j] = sc.nextInt();
	            }
	        }

	       
	        int sus = 0, jos = n - 1, stanga = 0, dreapta = n - 1;

	        System.out.println("Elementele matricei in spirală:");
	        while (sus <= jos && stanga <= dreapta) {
	            // parcurgem linia de sus: stanga -> dreapta
	            for (int j = stanga; j <= dreapta; j++) {
	                System.out.print(a[sus][j] + " ");
	            }
	            sus++; // urcam limita superioara

	            // parcurgem coloana dreapta: sus -> jos
	            for (int i = sus; i <= jos; i++) {
	                System.out.print(a[i][dreapta] + " ");
	            }
	            dreapta--; // coboram limita dreapta

	            // parcurgem linia de jos: dreapta -> stanga
	            if (sus <= jos) {
	                for (int j = dreapta; j >= stanga; j--) {
	                    System.out.print(a[jos][j] + " ");
	                }
	                jos--; // coboram limita inferioara
	            }

	            // parcurgem coloana stanga: jos -> sus
	            if (stanga <= dreapta) {
	                for (int i = jos; i >= sus; i--) {
	                    System.out.print(a[i][stanga] + " ");
	                }
	                stanga++; // urcam limita stanga
	            }
	        }

	        System.out.println();
	    }
	

}
