package Acasa;
import java.util.Scanner;
public class CifraMax {
	public static void main (String [] args) {
		Scanner sc= new Scanner (System.in);
		
		int n=sc.nextInt();
		int max=-1;
		int ap=0;
		while(n>0) {
			int c=n%10;
				if(c>max) { 
					max=c;
					ap=ap+1;}
				else 
				if(c==max) {
					ap=ap+1;}
			n=n/10;
		}
		System.out.println("Cifra maxima este " + max +" , "+ " Numarul de aparitii este " + ap);
	}
}
