package Acasa;
import java.util.Scanner;
public class BacktrackingReginaN {

	    static int n;
	    static int[] x;                                                    // x[k] = coloana damei de pe linia k

	                                                                      // verificare continuare
	    static boolean continuare(int k) {
	        for (int i = 0; i < k; i++) {
	            if (x[k] == x[i] || Math.abs(x[k] - x[i]) == k - i)                 
	                	          
	                return false;
	        }
	        return true;
	    }

	                                                                                
	    static void retSol() {
	        for (int i = 0; i < n; i++) {
	            System.out.println("Dama " + i +
	                               " pe linia " + i +
	                               " coloana " + x[i]);
	        }
	        System.out.println();
	    }

	    static void backtracking() {
	                                                                          // inițializare
	        for (int i = 0; i < n; i++)
	            x[i] = -1;

	        int k = 0;                                                     // linia curentă

	                                                                      // BACKTRACKING ITERATIV
	        while (k >= 0) {

	            if (k == n ) {
	                retSol();
	                k--;
	            }else{  
	                
	                    if (x[k]< n - 1) {                       // linia următoare
	                        x[k]++;
	                        if (continuare(k)) {
	                        	k++;
	                    }
	                } else {
	                x[k] = -1;
	                k--;                                                        // revenire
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

