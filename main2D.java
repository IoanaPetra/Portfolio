package AcasaJavaLab;

public class main2D {
	 // Metoda care calculează și afișează distanța până la punctele roșii
    public static void afiseazaDistantePuncteRosii(
            Punct2D[] puncte, int x, int y) {

        for (Punct2D p : puncte) {
            if (p.getCuloare().equalsIgnoreCase("rosu")) {
                double d = p.distantaFataDe(x, y);
                System.out.println(p + " -> distanta = " + d);
            }
        }
    }

    public static void main(String[] args) {

        // Definirea șirului de 5 puncte 2D
        Punct2D[] puncte = new Punct2D[5];
        puncte[0] = new Punct2D(1, 2, "rosu");
        puncte[1] = new Punct2D(3, 4, "albastru");
        puncte[2] = new Punct2D(5, 6, "rosu");
        puncte[3] = new Punct2D(7, 8);
        puncte[4] = new Punct2D(2, 1, "verde");

        // Apelul metodei
        afiseazaDistantePuncteRosii(puncte, 0, 0);
    }

}
