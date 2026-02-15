package Acasa;
import java.util.Scanner;
public class AAAAAAAAAAAAAAAA {
	

	    public static void main(String[] args) {
	    	Scanner sc = new Scanner(System.in);
	    	
	        int n = sc.nextInt();
	        int m = sc.nextInt();
	        int max = -1;
	        int poz = -1;
	        int [][]v = new int[n][m];
	        
	        for(int i=0;i<n;i++)
	            for(int j=0;j<m;j++)
	            	v[i][j] = sc.nextInt();
	        
	        for(int j=0;j<m;j++){
	            int contor = 0;
	            
	            for(int i=0;i<n;i++)
	            {
	                if(v[i][j]==10)
	                	contor++;
	            }
	            if(contor!=0 && contor>max){
	                max = contor;
	                poz = j;
	            }
	        }
	        if(poz!=-1)
	        	for(int i=0;i<n;i++)
	        		System.out.println(v[i][poz]+" ");
	        else System.out.print("Nicio coloana nu contine numarul 10"); 
	    }
}