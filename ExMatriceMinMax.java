package AcasaJavaLab;
import java.util.Scanner;
public class ExMatriceMinMax {
	public static void main (String [] args) {
		Scanner sc= new Scanner(System.in);
		
		System.out.print("Numarul de linii n: ");
		int n=sc.nextInt();
		System.out.print("Numarul de coloane m: ");
		int m=sc.nextInt();
		int [][]a= new int [n][m];
		
		for(int i=0; i<n; i++) {
			for(int j=0; j<m; j++) {
				a[i][j]=sc.nextInt();
			}
		}
		int min=a[0][0];
		int max=a[0][0];
		int linieMin=0;
		int linieMax=0;
		
		for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (a[i][j] < min) {
                    min = a[i][j];
                    linieMin = i;
                }
                if (a[i][j] > max) {
                    max = a[i][j];
                    linieMax = i;
                }
            }
		}  
		if (linieMin == linieMax) {
            System.out.println("Minimul si maximul sunt pe aceeasi linie: " + linieMin);
        } else {
            // interschimbam liniile
            for (int j = 0; j < m; j++) {
                int aux = a[linieMin][j];
                a[linieMin][j] = a[linieMax][j];
                a[linieMax][j] = aux;
            }
            System.out.println("Matricea dupa interschimbarea liniilor:");
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    System.out.print(a[i][j] + " ");
                }
                System.out.println();
            }
	
        }   }
}
