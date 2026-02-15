package JavaCurs;
import java.util.Scanner;
public class Patru {
    public static void Bubblesort(int[]a, int n){
        boolean eSortat;
        do{
            eSortat = true;
            
            for(int i = 0;i < n-1;i++){
            	
                if(a[i] > a[i+1])
                {
                    int aux = a[i];
                    a[i] = a[i+1];
                    a[i+1] = aux;
                    eSortat = false;
                }
            }
            
        }while(eSortat == false);
    }
    
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        
        System.out.print("n= ");
        int n = sc.nextInt();
        int[]a = new int [n];
        
        for(int i = 0;i < n;i++)
            a[i] = sc.nextInt();
        Bubblesort(a,n);
        
        for(int i = 0;i < n;i++) {
        	System.out.print( a[i] + " ");
        }
    }
}
