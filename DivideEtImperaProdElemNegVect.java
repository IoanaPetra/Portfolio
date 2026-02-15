package Acasa;
import java.util.Scanner;
public class DivideEtImperaProdElemNegVect {

		static int[] x;

		public static int produsNegativDI(int p, int u) {
			if (p == u) {  
				if (x[p] != 0) {  // doar element negativ
					return x[p];
				} else {
					return 1;   // ignorăm elementele pozitive
				}	
			} else {       // divide
				int m = (p + u) / 2;
				return produsNegativDI(p, m) * produsNegativDI(m + 1, u);
			}
		}

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.println("Introdu n= ");
	        int n = sc.nextInt();
	        x = new int[n];

	        for (int i = 0; i < n; i++) {
	            x[i] = sc.nextInt();
	        }

	        int produs = produsNegativDI(0, n - 1);
	        System.out.println(produs);
	    }
	

}

