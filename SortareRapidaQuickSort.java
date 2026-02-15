package Acasa;
import java.util.Scanner;
public class SortareRapidaQuickSort {

			static int[] x;
			public static void quickSort(int p, int u) {
				if(p<u) {
					int m=partitionare(p,u);
					quickSort(p,m);
					quickSort(m+1,u);
				}
			}
			 public static int partitionare(int p, int u) {
			        int piv = x[p];
			        int i = p - 1;
			        int j = u + 1;

			        while (true) {
			            do {
			                i++;
			            } while (x[i] < piv);

			            do {
			                j--;
			            } while (x[j] > piv);

			            if (i >= j)
			                return j;

			            int aux = x[i];
			            x[i] = x[j];
			            x[j] = aux;
			        }
			    }
			public static void main (String[] args) {
				Scanner sc = new Scanner(System.in);
				System.out.println("Introdu n= ");
				int n = sc.nextInt();
				x=new int [n];
				
				for(int i=0; i<n; i++) {
					x[i]=sc.nextInt();
				}
				quickSort(0,n-1);
				for(int i=0; i<n; i++) {
					System.out.println(x[i] + " ");
				}
			}
}
