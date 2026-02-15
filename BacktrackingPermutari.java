package Acasa;
import java.util.Scanner;
public class BacktrackingPermutari {

	    static int n;
	    static int[] x;                                    // vector de control (1..n)
	                                                       // functie continuare(k)
	    static boolean continuare(int k) {
	        for (int i = 0; i < k; i++) {
	            if (x[k] == x[i]) {
	                return false;
	            }
	        }
	        return true;
	    }
	                                                   // procedura retSol()
	    static void retSol() {
	        for (int i = 0; i < n; i++) {           // folosim x ca index pentru vectorul a
	            System.out.print(x[i] + " ");
	        }
	        System.out.println();
	    }
	    												// procedura backtracking
	    static void backtracking() {
	        for (int i = 0; i < n; i++) {
	            x[i] = 0;
	        }
	        int k = 0;
	        while (k >= 0) {
	            if (k == n) {
	                retSol();
	                k = k - 1;
	                
	            }else{
	            	
	                if (x[k] < n) {
	                    x[k] = x[k] + 1;
	                    
	                    if (continuare(k)) {
	                        k = k + 1;
	                    }
	                }else{
	                    x[k] = 0;
	                    k = k - 1;
	                }
	            }
	        }
	   }

	        public static void main(String[] args) {
	        	Scanner sc = new Scanner(System.in);

	        	System.out.print("n = ");
	        	n = sc.nextInt();

	        	x = new int[n];
	        	backtracking();
	}
}
