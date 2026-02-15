package Acasa;
import java.util.Scanner;
public class BazaSchimbata {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Numar in baza 10: ");
	        int n = sc.nextInt();

	        System.out.print("Baza p (p < 10): ");
	        int p = sc.nextInt();

	        int[] cifre = new int[1000000000]; // suficient de mare pentru numere intregi
	        int k = 0;

	        // calcul cifre
	        while (n > 0) {
	            cifre[k] = n % p;
	            n = n / p;
	            k++;
	        }

	        System.out.print("Numarul in baza " + p + " este: ");
	        
	        for (int i = k - 1; i >= 0; i--) {
	            System.out.print(cifre[i]);
	        }
	    }
	}

