package Acasa;
import java.util.Scanner;
public class ValoareaAbsoluta {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        int x = sc.nextInt();
	        int y;
	        
			if (x > 0) 
	            y = x;
	        else 
	        	y = -x;
	        
	        System.out.println(y);
	    }
	}

