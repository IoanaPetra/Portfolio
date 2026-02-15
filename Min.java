package Acasa;
import java.util.Scanner;
public class Min {
	public static void main (String [] args) {
		Scanner sc=new Scanner (System.in);
		System.out.print("Introduceți valoarea lui a: ");
        int a = sc.nextInt();
        System.out.print("Introduceți valoarea lui b: ");
        int b = sc.nextInt();
        System.out.print("Introduceți valoarea lui c: ");
        int c = sc.nextInt();
        System.out.print("Introduceți valoarea lui d: ");
        int d = sc.nextInt();

        int mini = a;
        if(b < mini) 
            mini = b;
        
        if(c < mini) 
            mini = c;
        
        if(d < mini) 
            mini = d;
        

        System.out.println("Cel mai mic element este: " + mini);

       }
}
       
