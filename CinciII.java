package JavaCurs;
import java.util.Scanner;
public class CinciII {
	
	public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("n = ");
	        int n = sc.nextInt();
	        int[] a = new int[n];

	        for (int i = 0; i < n; i++) {
	            a[i] = sc.nextInt();
	        }
	        int contor = 0;

	        for (int i = 0; i < n - 1; i++) {
	        	
	            for (int j = i + 1; j < n; j++) {
	            	
	                if (a[i] + a[j] > 0) {
	                    contor++;
	                }
	            }
	        }

	        System.out.println("Numarul de perechi este: " + contor);
	    }
	}

