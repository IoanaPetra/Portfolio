package Acasa;
import java.util.Scanner;
public class IntersectieIntervale{
	public static void main (String [] args) {
		Scanner sc= new Scanner (System.in);
		
		System.out.print("Introdu a: ");
        double a = sc.nextDouble();
        System.out.print("Introdu b: ");
        double b = sc.nextDouble();
        System.out.print("Introdu c: ");
        double c = sc.nextDouble();
        System.out.print("Introdu d: ");
        double d = sc.nextDouble();

        
        double inceputIntersectie = Math.max(a, c);
        double sfarsitIntersectie = Math.min(b, d);

        if (inceputIntersectie >= sfarsitIntersectie) {
            System.out.println("Intersecția este vidă.");
        } else {
            System.out.println("Intersecția este: [" + inceputIntersectie + ", " + sfarsitIntersectie + ")");
        }

        
        double inceputReuniune = Math.min(a, c);
        double sfarsitReuniune = Math.max(b, d);

        System.out.println("Reuniunea este: [" + inceputReuniune + ", " + sfarsitReuniune + "]");
    }

	}
