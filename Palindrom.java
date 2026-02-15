package Acasa;
import java.util.Scanner;
public class Palindrom {	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        
	        System.out.print("Introdu numarul: ");
	        int n = sc.nextInt();

	        int original = n;
	        int invers = 0;

	        while (n > 0) {
	            
	            invers = invers * 10 + n % 10;// n%10 este cifra
	            n = n / 10;
	        }

	        if (invers == original) 
	            System.out.println("Numarul este palindrom");
	         else 
	            System.out.println("Numarul nu este palindrom");
	        
	    }
	}


