
package Acasa;
import java.util.Scanner;
public class SortareBubble {
	public static void main (String [] args) {
		Scanner sc=new Scanner (System.in);
		
		System.out.println("Cate valori vrei sa introduci ?");
		int n=sc.nextInt();
		int []x=new int [n];
		
		for(int i=0;i<=n-1;i++) {
			x[i]=sc.nextInt();
		}
			boolean eSort;
			do {
				eSort=true;
			
				for(int i=0;i<=n-2;i++) {
					if(x[i]>x[i+1]) {
						int aux=x[i];
						x[i]=x[i+1];
						x[i+1]=aux;
						eSort=false;
					}
				}
			}while(!eSort);	
			 for(int i=0;i<=n-1;i++) {
				System.out.print(x[i]+ " "); 
			 }
	}
}
