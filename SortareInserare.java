package Acasa;
import java.util.Scanner;
public class SortareInserare {
	public static void main (String [] args) {
		Scanner sc =new Scanner (System.in);
		
		int n=sc.nextInt();
		int []x=new int [n];
		int i,j;
		
		for(i=0;i<n;i++) {
			x[i]=sc.nextInt();
		}
		for(i=1;i<n;i++) {
			int aux=x[i];
			 j=i-1;
			 while (j>=0 && x[j]>aux) {
				 	x[j+1]=x[j];
				 	j=j-1;
			 }
			 x[j+1]=aux;
		}
		for(i=0;i<n;i++) {
		   System.out.print(x[i]+ " ");
	}
  }
}
