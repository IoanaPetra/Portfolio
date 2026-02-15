package AcasaJavaLab;
import java.util.Scanner;
public class Question4 {
	

	    // Methode: Einlesen eines Vektors
	 
	    public static int[] leseVektor() {
	    	Scanner sc = new Scanner(System.in);
	     
	    	System.out.print("n = ");
	        int n = sc.nextInt();
	        int[] v = new int[n];
	        
	        System.out.println("Vektor mit " + n + " Elementen eingeben");

	        for (int i = 0; i < n; i++) {
	            System.out.print("v[" + i + "] = ");
         
				v[i] = sc.nextInt();
	        }
	        return v;
	    }

	    public static void main(String[] args) {
	       
	        int[] v = leseVektor();

	        for (int i = 0; i < v.length; i++) {
	            System.out.println("v[" + i + "] = " + v[i]);
	        }
	    }
	}
