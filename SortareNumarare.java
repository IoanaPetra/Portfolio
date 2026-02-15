package Acasa;
import java.util.Scanner;
public class SortareNumarare {
	public static void main (String [] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.print("n=");
		int n=sc.nextInt();
		int []a=new int [n];
		int []b=new int [n];
		int []c=new int [n];
		int i,j;
		
		for(i=0;i<n;i++) {
			a[i]=sc.nextInt();
			c[i]=a[i];
			b[i]=0;
		}
			for(i=0;i<n-1;i++) {
				
				for(j=i+1;j<n;j++) {
					
					if(a[i]<a[j]) 
						b[j]=b[j]+1;
					else 
						b[i]=b[i]+1;
				}
			}
			
			for(i=0;i<n;i++) {
				a[b[i]]=c[i];
			}
			System.out.println("Vector sortat:");
			for(i=0;i<n;i++) {
				System.out.print(a[i]+ " ");
			}
		}
}
