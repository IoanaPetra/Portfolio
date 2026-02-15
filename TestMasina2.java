package lab7;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
public class TestMasina2 {
	public static ArrayList<Masina>citireFisier() {
		ArrayList<Masina> masini=new ArrayList<Masina>();
		try {
		    Scanner sc= new Scanner (new File("masini.txt"));//Citire
		    String linie="";
		    while(sc.hasNextLine()) {
		    	linie = sc.nextLine();
		    	String[] l=linie.split("_");
		    	String marca=l[0];
		    	String culoare =l[1];
		    	int an=Integer.parseInt(l[2]);
		    	Masina nr=new Masina(marca, culoare, an);
		    	masini.add(nr);
		      }
	sc.close();
		} catch (FileNotFoundException ex) {
			System.out.println("Fisier inexistent");
		}
		return masini; 
	}

	public static void sortare(ArrayList<Masina> v) {
		boolean ok=false;
		Masina aux=null;
		int n=v.size();
		for(int i=0;i<n-1;i++) {
			for(int j=0; j<n-i-1;j++) {
				if(v.get(j).getAnFabricatie()< v.get(j+1).getAnFabricatie()) {
					aux=v.get(j); //aux=v[j];
					v.set(j, v.get(j+1)); //v[j]=v[j+1]
					v.set(j+1,aux);//v[j+1]=aux
					ok=true;
				}
			}
			if(!ok)
				i=n-1;
			
		}
		
	}
	public static void main(String[] args) {
		ArrayList<Masina> v=citireFisier();
		System.out.println(v);
		sortare(v);
		System.out.println(v);
	}
}
