package Acasa;
import java.util.Scanner;
public class SumaCifrelor {
	public static void main (String  [] args) {
		Scanner sc= new Scanner (System.in);
		
		int s=0;
		int c=0;
		System.out.println("Introdu numarul: ");
		int n=sc.nextInt();
		while(n>0) {
			c = n%10;
			s = s+c;
			n=n/10;
		}
		System.out.println(s);
	}
}
