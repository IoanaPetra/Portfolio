package Acasa;
import java.util.Scanner;
public class BazaPSchimbataInZece {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Baza p (p < 10): ");
	        int p = sc.nextInt();

	        System.out.print("Numar in baza " + p + ": ");
	        int n = sc.nextInt();

	        int valoare = 0;    // valoarea finala in baza 10
	        int putere = 1;     // p^0 la inceput

	        while (n > 0) {
	            int cifra = n % 10;        // luam ultima cifra
	            valoare += cifra * putere; // adaugam la valoarea finala
	            n = n / 10;                // eliminam ultima cifra
	            putere = putere * p;       // cresc puterea lui p
	        }

	        System.out.println("Valoarea in baza 10 este: " + valoare);
	    }
	}
