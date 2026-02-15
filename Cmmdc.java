package Acasa;
import java.util.Scanner;
public class Cmmdc {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Numar elemente n = ");
	        int n = sc.nextInt();

	        int[] a = new int[n];
	        int[] b = new int[n];

	        System.out.println("Elemente vector a:");
	        for (int i = 0; i < n; i++) {
	            a[i] = sc.nextInt();
	        }

	        System.out.println("Elemente vector b:");
	        for (int i = 0; i < n; i++) {
	            b[i] = sc.nextInt();
	        }

	        
	        for (int i = 0; i < n; i++) {
	            int m = a[i];
	            int n1 = b[i];  
	            int r;

	            while (n1 != 0) {
	                r = m % n1;
	                m = n1;
	                n1 = r;
	            }

	            System.out.println("CMMDc(" + a[i] + ", " + b[i] + ") = " + m);
	        }
	    }
	}

