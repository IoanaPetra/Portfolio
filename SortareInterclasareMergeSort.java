package Acasa;
import java.util.Scanner;
public class SortareInterclasareMergeSort {
	static int [] x;
	static int [] y;
	
	public static void mergeSort( int p, int u) {
		if(p<u) {
			int m=(p+u)/2;
			mergeSort(p, m);
			mergeSort(m+1, u);
			interclasare(p, m, u);
		}
	}
	public static void interclasare (int p, int m, int u){
		int i=p;
		int j=m+1;
		int k=0;
		while (i <= m && j <= u) {
            if (x[i] < x[j]) {
                y[k++] = x[i++];
                
            } else {
                y[k++] = x[j++];
                
            }
            
        }

        // elemente rămase din prima jumătate
        for (int l = i; l <= m; l++) {
            y[k++] = x[l];
            
        }

        // elemente rămase din a doua jumătate
        for (int l = j; l <= u; l++) {
            y[k++] = x[l];
           
        }

        // copiere înapoi în vectorul x
        for (int l = p; l <= u; l++) {
            x[l] = y[l - p];
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introdu n= ");
        int n = sc.nextInt();
        x = new int[n];
        y = new int[n];

        for (int i = 0; i < n; i++) {
            x[i] = sc.nextInt();
        }

        mergeSort(0, n - 1);

        for (int i = 0; i < n; i++) {
            System.out.print(x[i] + " ");
        }
    }
}