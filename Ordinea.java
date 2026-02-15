package Acasa;
import java.util.Scanner;
public class Ordinea {
	public static void main (String [] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Scrie cate numere vrei sa introduci: ");
		int n=sc.nextInt();
		
		System.out.println("Introdu numaruln 1: ");
		int x=sc.nextInt();
		boolean crescator=true;
		
		for(int i=2;i<=n;i++) {
			
			System.out.println("Introduceți numărul " + i );
				int a=sc.nextInt();
				if(a<=x) {
					crescator=false;
				}
				x=a;
			}
			if(crescator)
				System.out.println("Numerele sunt in ordine crescatoare. ");
			else 
				System.out.println("Numerele nu sunt în ordine crescătoare. ");
		}
	}
	

