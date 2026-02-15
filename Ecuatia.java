package Acasa;
import java.util.Scanner;
public class Ecuatia {
    public static void main (String[] args) {
    	Scanner sc=new Scanner(System.in);
    	double a=sc.nextDouble();
    	double b=sc.nextDouble();
    	double x;
    	if(a!=0)
    		{x=-b/a;
    		System.out.println(x);
    		}else {
    		if(b!=0) {
    			System.out.println("Ecuatia nu are solutii");
    		}else 
    		{	System.out.println("solutia este spatiul real");
    		}
    		}
    }
}
