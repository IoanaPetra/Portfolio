package Acasa;
import java.util.Scanner;
public class GreedyTimpMediuAsteptare {
	
	    public static void main(String[] args) {
	        Scanner sc=new Scanner(System.in);

	        System.out.print("Cate valori introduci? ");
	        int n=sc.nextInt();
	        
	        int[] t=new int[n];

	        System.out.println("Introdu valorile:");
	        for(int i=0; i<n; i++) {
	            t[i]=sc.nextInt();
	        }

	        quicksort(t, 0, n-1);

	        int suma=0;
	        int c=0;

	        for(int i=0; i<n; i++){
	            c += t[i];    
	            suma += c;    
	        }

	        double timpMediu=(double)suma/n;

	        System.out.println("Suma timpilor cumulativi: " + suma);
	        System.out.println("Timpul mediu de asteptare: " + timpMediu);

	    }

	    
	    public static void quicksort(int[] t, int p, int u){
	        if(p<u){
	            int mij=partitionare(t, p, u);
	            quicksort(t, p, mij-1);
	            quicksort(t, mij+1, u);
	        }
	    }  
	    public static int partitionare(int[] t, int p, int u){

	        int pivot=t[u];
	        int i=p;

	        for(int j=p; j<u; j++){
	            if(t[j]<pivot){
	                
	                int aux=t[i];
	                t[i]=t[j];
	                t[j]=aux;
	                i++;
	            }
	        }

	        
	        int aux=t[i];
	        t[i]=t[u];
	        t[u]=aux;

	        return i;
	    }
}
