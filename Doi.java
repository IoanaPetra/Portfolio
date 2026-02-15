package JavaCurs;
import java.util.Scanner;
public class Doi {
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("M prefixul cautat: ");
	        int m = sc.nextInt();
	        System.out.print("N limita superioara: ");
	        int n = sc.nextInt();

	        String prefix = String.valueOf(m);

	        System.out.println("Numerele i pentru care i^2 incepe cu " + m );
	        boolean gasit = false;

	        for (int i = 1; i <= n; i++) {
	            long patrat = (long) i * i; 
	            String patratStr = String.valueOf(patrat);

	            if (patratStr.startsWith(prefix)) {
	                System.out.println(i + " (pentru ca " + i + "^2 = " + patrat + ")");
	                gasit = true;
	            }
	        }

	        if (!gasit) {
	            System.out.println("Nu s au gasit numere in intervalul [1, " + n + "].");
	        }
	    }
	}

