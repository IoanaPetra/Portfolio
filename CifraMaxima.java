package Acasa;
import java.util.Scanner;
public class CifraMaxima {
 public static void main (String [] args) {
	 Scanner sc=new Scanner(System.in);
	 
	 System.out.print("n= ");
	 int n=sc.nextInt(); // numarul de cifre
	 int []v= new int [10]; //10 elemente de la 0->9
	 int i;
	 
	 for(i=0; i<n; i++) {
		 int cifra=sc.nextInt(); //prima cifra
		 v[cifra]=v[cifra]+1; // numara de cate ori apare cifra
	 }
	 int max=v[0]; //retine de cate ori apare cifra
	 int CifraMax=0; // retine locul pe care se afla cifra 
	                 // cea mai mare (i)
	 
	 for (i=1; i<=9; i++) {
		 if(v[i]>max) {
			 max=v[i];
			 CifraMax=i;
		 }
	 }
	 System.out.println("\n Cifra care apare de cele mai multe ori este : " + CifraMax );
	 System.out.print("Cifra apare de " +max+ " ori ");
	 
 }
}
