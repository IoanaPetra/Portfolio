package AF;
import java.util.Scanner;
public class Test {
	public static void main (String [] args) {
		Scanner sc=new Scanner(System.in);
		
        System.out.print("Introduceti n (n>2): ");
        int n=sc.nextInt();
        int[] a=new int[n];

        System.out.println("Introduceti elementele:");
        for(int i=0; i<n; i++) {
            a[i]=sc.nextInt();
        }

        int s=0;
        boolean exista=false;
        for(int i=0; i<n; i++) {
            if (i%2==0 && a[i]%2==0) {
                s=s+a[i];
                exista=true;
            }
            
        }

        if(exista) {
            System.out.println("Suma elementelor pare de pe pozitiile pare este: "+s);
        } else { System.out.println("Nu exista elemente pare pe pozitii pare!!");
       
        }
        
        
    }
}

