package Acasa;
import java.util.Scanner;
public class VectorSumaElem {
	public static void main (String [] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Cate valori are vectorul?");
		int n=sc.nextInt();
		int []x=new int [n];
		int s=0;
		for(int i=0;i<=n-1;i++) {
			x[i]=sc.nextInt();
			s=s+x[i];
		}
		System.out.println(s);
	}
}
