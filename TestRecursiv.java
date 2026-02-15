package AF;
import java.util.Scanner;
public class TestRecursiv {


	public static void citirea(int[] a,int i,Scanner sc) {
		        if(i==a.length) {
		            return ;
		        }
		        a[i]=sc.nextInt();
		        citirea(a,i+1,sc);    }
  
		    public static int suma(int[] a,int i) {
		        if(i==a.length) {
		            return 0;  
		         }
		        if(i%2==0 && a[i]%2==0) {
		            return a[i]+suma(a,i+1);
		        } else {
		            return suma(a,i+1);
		            
		     
		        }
		    }

		    
		   
		    public static void main(String[] args) {
		        Scanner sc=new Scanner(System.in);

		        System.out.print("Introduceti n (n>2): ");
		        int n=sc.nextInt();
		        int[] a=new int[n];

		        System.out.println("Introduceti elementele: ");
		        citirea(a,0,sc);
		        int s=suma(a,0);

		        if(s!=0 && s>=0) {
		            System.out.println("Suma elementelor pare de pe pozitiile pare este: "+s);
		        } else { System.out.println("Nu exista elemente pare pe pozitii pare!!!!!!!!!");
		 
		        }
		    }


	
 
}

