package Acasa;
import java.util.Scanner;

public class BacktrackingCombinari {
	
	static int n, m;
	static int [] x;
	
	static void retSol() {
		for(int i=0; i<m; i++) {
			System.out.print(x[i]+ " ");
		}
		System.out.println();
	}
	static boolean continuare(int k) {
		if( k>0 && x[k]<=x[k-1] ) {
			return false;
		}else {
			return true;
		}
	}
	
	static void backtracking() {
		for(int i=0; i<m; i++) {
			x[i]=0;
		}
		int k=0;
		while(k >= 0) {
			if(k == m) {
				retSol();
				k--;
			}else {
				if(x[k] < n) {
					x[k]++;
					if(continuare (k)) {
					k++;
					}
				}else {
					x[k]=0;
					k--;
				}
			}
		}
	}
	public static void main (String [] args) {
		Scanner sc= new Scanner(System.in);
		
		System.out.print("n= ");
		n=sc.nextInt();
		
		System.out.print("m= ");
		m=sc.nextInt();
		x=new int [m];
		
		backtracking();
		
	}

}