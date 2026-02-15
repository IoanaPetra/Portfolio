package Acasa;
import java.util.Scanner;
public class ProdusScalar {
	public static void main (String [] args) {
		Scanner sc = new Scanner ( System.in);
		
		System.out.print("n= ");
		int n=sc.nextInt();
		int [] a= new int [n];
		int [] b= new int [n];
		int i; int s=0; int p;
		
		for(i=0; i<n; i++) {
			a[i]= sc.nextInt();
		}
		for(i=0; i<n; i++) {
			
			b[i]= sc.nextInt();
		}
		for(i=0; i<n; i++) {
			p=a[i]*b[i];
			s=s+p;
		}
		System.out.println("Rezultatul este: " + s);
	}
}
