package Acasa;
import java.util.Scanner;
public class IntersectieReuniuneDiferenta {
	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        
	        System.out.println("Cate elemente are a ?");
	        int n = sc.nextInt();
	        int[] a = new int[n];
	        for (int i = 0; i < n; i++) {
	        	System.out.println("Introdu elementele lui a: ");
	            a[i] = sc.nextInt();
	        }

	        System.out.println("Cate elemente are b ?");
	        int m = sc.nextInt();
	        int[] b = new int[m];
	        for (int i = 0; i < m; i++) {
	        	System.out.println("Introdu elementele lui b: ");
	            b[i] = sc.nextInt();
	        }

	        // Intersecția A ∩ B
	        System.out.print("Intersectia: ");
	        for (int i = 0; i < n; i++) {
	            boolean gasit = false;
	            for (int j = 0; j < m; j++) {
	                if (a[i] == b[j]) {
	                    gasit = true;
	                }
	            }
	            if (gasit) {
	                System.out.print(a[i] + " ");
	            }
	        }

	        // Reuniunea A ∪ B
	        System.out.print("\nReuniunea: ");
	        for (int i = 0; i < n; i++) {
	            System.out.print(a[i] + " ");
	        }
	        for (int j = 0; j < m; j++) {
	            boolean gasit = false;
	            for (int i = 0; i < n; i++) {
	                if (b[j] == a[i]) {
	                    gasit = true;
	                }
	            }
	            if (!gasit) {
	                System.out.print(b[j] + " ");
	            }
	        }

	        // Diferența A − B
	        System.out.print("\nDiferenta A - B: ");
	        for (int i = 0; i < n; i++) {
	            boolean gasit = false;
	            for (int j = 0; j < m; j++) {
	                if (a[i] == b[j]) {
	                    gasit = true;
	                }
	            }
	            if (!gasit) {
	                System.out.print(a[i] + " ");
	            }
	        }
	    }
	}

