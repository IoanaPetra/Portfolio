package Acasa;
import java.util.Scanner;
public class DivideEtImperaProdusElemVector {
	
		static int[] x;

		public static int produsDI(int p, int u) {
			if (p == u) { 
				 
					return x[p];
				
			} else {     
				int m = (p + u) / 2;
				return produsDI(p, m) * produsDI(m + 1, u);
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

	        int produs = produsDI(0, n - 1);
	        System.out.println(produs);
	    }
	

}
