package Acasa;
import java.util.Scanner;
public class VectorMinimElem {
	public static void main (String [] args) {
		Scanner sc=new Scanner (System.in);
		
		System.out.println("Cate valori doriti sa introduceti?");
		int n=sc.nextInt();
		int []x=new int [n];
		int mini=1000000000;
		
		for (int i=0;i<=n-1;i++) {
			x[i]=sc.nextInt();
			
			if(x[i]<mini) {
				mini=x[i];
			}
		}
		System.out.println(mini);
	}
}
