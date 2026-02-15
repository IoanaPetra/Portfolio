package Acasa;
import java.util.Scanner;
public class BacktrackingAranjamente {

	
	    static int n, m;
	    static int[] x;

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
	        for (int i = 0; i < m; i++) {
	            System.out.print(x[i] + " ");
	        }
	        System.out.println();
	    }

	    static void backtracking() {
	        // pentru i = 0, m-1 → x[i] = 0
	        for (int i = 0; i < m; i++) {
	            x[i] = 0;
	        }

	        int k = 0;
	        // cat timp k >= 0
	        while (k >= 0) {
	            if (k == m) {
	                // am gasit o solutie
	                retSol();
	                k = k - 1;
	            }else {
	                if (x[k] < n) {
	                    x[k] = x[k] + 1;

	                    if (continuare(k)) {
	                        k = k + 1;
	                    }
	                } else {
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

	        System.out.print("m = ");
	        m = sc.nextInt();

	        x = new int[m];
	        backtracking();
	    }
	}

