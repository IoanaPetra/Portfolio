package Acasa;
import java.util.Scanner;
public class Interclasare {
	public static void main (String [] args) {
		Scanner sc=new Scanner (System.in );
		
		System.out.print("n= ");
		int n =sc.nextInt();
		System.out.print("m= ");
		int m =sc.nextInt();
		
		int []a= new int [n];
		int []b=new int [m];
		int []c=new int [n+m];
		
		for (int i=0; i<n;i++) {
			a[i]=sc.nextInt();
		}
		for (int i=0; i<m;i++) {
			b[i]=sc.nextInt();
		}
		
		int i=0, j=0, k=0;
		
		while(i<n && j<m) {
			if(a[i]<=b[j]) {
				c[k]=a[i];
				i++;
				k++;
			}else {
				c[k]=b[j];
				j++;
				k++;
			}
		}
		while(i<n) {
			c[k]=a[i];
			i++;
			k++;
		}
		while (j<m) {
			c[k]=b[j];
			j++;
			k++;
		}
		for ( k=0; k<n+m; k++) {
			System.out.print(c[k] + ", ");
		}
	}
}

