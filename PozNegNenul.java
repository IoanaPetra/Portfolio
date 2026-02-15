package Acasa;
import java.util.Scanner;
public class PozNegNenul {
	public static void main (String[] args) {
		Scanner sc=new Scanner (System.in);
		
		System.out.println("Scrie cate numere vrei sa introduci: ");
		int n=sc.nextInt();
		int poz=0;
		int neg=0;
		int nul=0;
		
		for(int i=1;i<=n;i++) {
			System.out.println("Introdu numarul: ");
			int x=sc.nextInt();
			if(x<0) 
				neg=neg+1;
			else 
				if(x>0)
					poz=poz+1;
				else
					nul=nul+1;
			}
		System.out.println("Negative: " + neg+ " Pozitive: " + poz+ " Nule: " + nul);
		
	}
}
