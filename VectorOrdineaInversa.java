package Acasa;
import java.util.Scanner;
public class VectorOrdineaInversa {
	public static void main (String [] args) {
		Scanner sc= new Scanner (System.in);
		System.out.println("Cate valori are vectorul:");
  		
		int n=sc.nextInt();
		int [] x=new int [n];
				
		for(int i=0; i<=n-1; i++) // i<n
		{  	System.out.println("Introdu valorile");
			x[i]= sc.nextInt();
		}
		
		for(int i=n-1; i>=0; i--) {
			System.out.println(x[i]);
		}
	}
}
