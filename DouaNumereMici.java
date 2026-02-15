package Acasa;
import java.util.Scanner;
public class DouaNumereMici {
	public static void main (String [] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Cate valori vreti sa introduceti ?");
		int n=sc.nextInt();
		int []x=new int [n];
		int i;
		int mini1=1000000000 , mini2=100000000;
		
		for(i=0;i<n;i++) {
			x[i]=sc.nextInt();
		}
			
		if(x[0]<x[1]) {
				mini1=x[0];
				mini2=x[1];
		}else {
				mini1=x[1];
				mini2=x[0];
			  }
			for(i=2;i<n;i++) {
				if(x[i]<mini1) {
					mini2=mini1;
					mini1=x[i];
				}else if(x[i]<mini2) {
					mini2=x[i];
				}
			}
		
		System.out.print("mini1: " + mini1+ " , " + "mini2: " +mini2);
	}
}
