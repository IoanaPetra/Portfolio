package JavaCurs;
import java.util.Scanner;
public class SaseII {
	
	    public static long ackermann(long m, long n) {
	        if (m == 0) {
	            return n+1;
	        } else 
	        	if (n == 0) {
	            return ackermann(m - 1, 1);
	        } else {
	            return ackermann(m - 1, ackermann(m, n - 1));
	        }
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Introdu m: ");
	        long m = sc.nextLong();

	        System.out.print("Introdu n: ");
	        long n = sc.nextLong();

	        System.out.println("Rezultat: " + ackermann(m, n));

	    }
	}

