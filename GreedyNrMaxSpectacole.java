package Acasa;
import java.util.Scanner;
public class GreedyNrMaxSpectacole {

		public static void main (String[] args) {
			Scanner sc= new Scanner (System.in);
			
			System.out.println("Numarul de spectacole: ");
			int n= sc.nextInt();
			int[]s= new int[n];
			int[]t= new int[n];
			for(int i=0;i<n;i++) {
				
				s[i]=sc.nextInt();
				t[i]=sc.nextInt();
			}
			quicksort(0, n-1,t,s);
			int j=0;
			System.out.println("Spectacolul de la " + s[0]+ " la " + t[0]);
			for(int i=1;i<n;i++) {
				
				if(s[i]>= t[j]) {
					
					System.out.println("Spectacolul de la " +s[i]+ " la " +t[i]);
					j=i;
				}
			}
		}
		public static void quicksort (int p, int u, int[] s, int[] t){
		
			if(p<u) {				
				int mij=partitionare(p,u,s,t);
				quicksort(p, mij-1 ,s ,t);
				quicksort(mij+1,u,s,t);
			}		
		}
		 public static int partitionare (int p, int u, int[]s, int[]t) {
		
		 int i= p;
		 for(int j=p;j<u; j++) {
			 
			 if(t[j]<t[u]) {
				int aux=t[j];
				 t[j]=t[i];
				 t[i]=aux;
				 aux=s[j];
				 s[j]=s[i];
				 s[i]=aux;
				 i=i+1;				 
			 }
		 }		 
		 int aux=t[i];
		 t[i]=t[u];
		 t[u]=aux;
		 aux=s[i];
		 s[i]=s[u];
		 s[u]=aux;
		 
		 return i;
	 }
	}
