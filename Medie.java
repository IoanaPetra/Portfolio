package Acasa;
import java.util.Scanner;
public class Medie {
	public static void main (String [] args) {
		Scanner sc=new Scanner (System.in);
		
		int s=0;
		int nr=0;
		while(s<=1000) {
			System.out.println("Introdu numarul");
			int n=sc.nextInt();
			s=s+n;
			nr=nr+1;			
		}
		int media= s/nr;
		 System.out.println(media);
	}
}
