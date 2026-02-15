package Acasa;
import java.util.Scanner;
public class BacktrackingProdusCartezian {

	    static int n;           
	    static int[][] A;       
	    static int[] x;         

	    // afisarea unei solutii
	    static void retSol() {
	        for (int i = 0; i < n; i++) {
	            System.out.print(A[i][x[i]] + " ");
	        }
	        System.out.println();
	    }

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("n = ");
	        n = sc.nextInt();

	        A = new int[n][];
	        x = new int[n];

	        // citim fiecare multime
	        for (int k = 0; k < n; k++) {
	            System.out.print("Numar elemente A" + (k + 1) + " = ");
	            int dim = sc.nextInt();

	            A[k] = new int[dim];

	            System.out.println("Elementele multimii A" + (k + 1) + ":");
	            for (int i = 0; i < dim; i++) {
	                A[k][i] = sc.nextInt();
	            }

	            x[k] = -1;   // initializare corecta pentru backtracking
	        }

	        int k = 0;   // incepem cu prima multime

	        // BACKTRACKING ITERATIV
	        while (k >= 0) {

	            if (x[k] < A[k].length - 1) {
	                x[k]++;  // alegem urmatorul element

	                if (k == n - 1) {
	                    retSol();  // solutie completa
	                } else {
	                    k++;       // trecem la urmatoarea multime
	                    x[k] = -1; // initializare indice noua multime
	                }

	            } else {
	                x[k] = -1;  // resetare indice
	                k--;        // revenire la multimea precedenta
	            }
	        }

	        
	    }
	

}
