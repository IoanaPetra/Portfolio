package Acasa;
import java.util.Scanner;
public class DivideEtImperaVerifSortatVect {
	

	    static int[] x;

	    public static boolean esteSortat(int p, int u) {
	        if (p >= u) {
	            return true;
	        }

	        int m = (p + u) / 2;
	        return esteSortat(p, m) && esteSortat(m + 1, u) && x[m] <= x[m + 1];
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.println("n= ");
	        int n = sc.nextInt();
	        x = new int[n];

	        for (int i = 0; i < n; i++) {
	            x[i] = sc.nextInt();
	        }

	        if (esteSortat(0, n - 1))
	            System.out.println("Sir sortat crescator");
	        else
	            System.out.println("Sir nesortat");
	    }
	}

