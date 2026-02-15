package Acasa;
import java.util.Scanner;
public class SortareSelect {
 public static void main (String [] args) {
	 Scanner sc=new Scanner (System.in);
	 System.out.println("Cate valori doriti sa introduceti?");
	 int n=sc.nextInt();
	 int []x=new int [n];
	
	 
	 for(int i=0;i<=n-1;i++) {
		 x[i]=sc.nextInt();
	 }
	 for(int i=0;i<=n-2;i++) {
		 int pozMin=i;
	 
		 for(int j=i+1;j<=n-1;j++) {
			 
	
			 if(x[j]< x[pozMin]) {
				 pozMin=j;
			 }
		 }  
			 int aux=x[i];
			 x[i]=x[pozMin];
			 x[pozMin]=aux;
	 }
	 for(int i=0;i<=n-1;i++) {
		 System.out.print(x[i]+ " ");
	 }
	}
} 	
