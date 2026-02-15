package Acasa;
import java.util.Scanner;
public class Prim {
	public static void main (String [] args) {
		Scanner sc=new Scanner (System.in);
		int p=sc.nextInt();
		
		if (p < 2) {
            System.out.println("NU este prim");
            return;
        }

        boolean prim = true;
        for (int i = 2; i * i <= p; i++) {	
            if (p % i == 0) {
                prim = false;
                break;
            }
        }

        if (prim) {
            System.out.println("Este prim");
        } else {
            System.out.println("NU este prim");
        }
	}
}