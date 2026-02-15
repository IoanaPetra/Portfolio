package JavaCurs;
import java.util.Scanner;
public class Unu {
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        
	        System.out.print("Introduceți numărul n: ");
	        int n = sc.nextInt();
	        
	        int copie = n;
	        int nrCifre = 0;
	        
	        while (copie > 9){
	            copie= copie/10;
	            nrCifre++;
	        }
	        
	        if (copie <= 9) 
	        	nrCifre=nrCifre + 1;
	        int[] v = new int[nrCifre];
	        int i = nrCifre - 1; 
	        
	                   
	        while (n > 0) {
	            int rest = n%10; 
	            int c = n / 10;  

	            v[i] = rest;       
	            n = c;           
	            i= i-1;               
	        }

	        System.out.print("Vectorul: ");
	        
	        for (int element:v) {
	            System.out.print(element +",");
	        }
	    }
  }
