package Acasa;
import java.util.Scanner;
public class Max {
	public static void main (String[] args) {
		Scanner sc = new Scanner ( System.in);
		System.out.println("Introdu numarul de valori: ");
		int n=sc.nextInt();
		int max=-1;
		for(int i=1;i<=n;i++) {
				System.out.println("Introdu numarul: ");
			int x=sc.nextInt();
			if(x>max) {
				max=x;
			}
		}
		System.out.println("Maximul este: " +max);
		
	}
}
