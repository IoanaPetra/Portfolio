package Acasa;
import java.util.Scanner;
public class Suma {
	public static void main (String [] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Cate numere sunt");
		int n= sc.nextInt();
		int s=0;
		for(int i=1;i<=n;i++)
		{
			int x= sc.nextInt();
			s=s+x;
		}
		System.out.println("suma lor este: " + s);
	}
}
