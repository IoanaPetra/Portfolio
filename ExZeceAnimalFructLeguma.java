package AcasaJavaLab;
import java.util.Scanner;
public class ExZeceAnimalFructLeguma {
	public static void main(String[] args) {

	    Scanner sc = new Scanner(System.in);

	    System.out.print("Animal, leguma sau fruct? ");
	    String tip = sc.next();

	    System.out.print("Este mic sau mare? ");
	    String dimensiune = sc.next();

	    if (dimensiune.equals("mic")) {
	        if (tip.equals("animal")) {
	            System.out.println("Cuvantul este: Catel");
	        } else if (tip.equals("leguma")) {
	            System.out.println("Cuvantul este: Mazare");
	        } else if (tip.equals("fruct")) {
	            System.out.println("Cuvantul este: Zmeura");
	        }
	    }

	    if (dimensiune.equals("mare")) {
	        if (tip.equals("animal")) {
	            System.out.println("Cuvantul este: Elefant");
	        } else if (tip.equals("leguma")) {
	            System.out.println("Cuvantul este: Dovleac");
	        } else if (tip.equals("fruct")) {
	            System.out.println("Cuvantul este: Pepene");
	        }
	    }

	    
	}


	}


