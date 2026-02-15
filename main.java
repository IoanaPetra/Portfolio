package AcasaJavaLab;

import java.io.File;
import java.util.Scanner;

public class main {
    public static void main(String[] args) throws Exception {

        // --- 1. Vector persoane pentru locurile bune ---
        Persoana[] persoaneBune = new Persoana[10];
        Scanner sc1 = new Scanner(new File("src/persoana.txt"));
        int i = 0;
        while (sc1.hasNext() && i < 10) {
            String nume = sc1.next();
            String prenume = sc1.next();
            String cnp = sc1.next();
            int varsta = sc1.nextInt();
            persoaneBune[i] = new Persoana(nume, prenume, cnp, varsta);
            i++;
        }
        sc1.close();

        // --- 2. Creare sala ---
        int[][] sala = new int[7][10];
        int numarLoc = 1;
        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 10; c++) {
                sala[r][c] = numarLoc++;
            }
        }

        // --- 3. Afisare sala ---
        System.out.println("ECRANUL");
        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 10; c++) {
                System.out.print(sala[r][c] + "\t");
            }
            System.out.println();
        }

        // --- 4. Locuri bune ---
        int indexPersoana = 0;
        int[] coloaneMijloc = {3, 4, 5, 6};
        System.out.println("\nPersoanele se aseaza pe locurile cele mai bune:");
        for (int r = 6; r >= 0 && indexPersoana < persoaneBune.length; r--) {
            for (int c : coloaneMijloc) {
                if (indexPersoana < persoaneBune.length) {
                    System.out.println(
                        persoaneBune[indexPersoana].getNume() + " " +
                        persoaneBune[indexPersoana].getPrenume() + " - " +
                        "CNP: " + persoaneBune[indexPersoana].getCnp() + " - " +
                        "Varsta: " + persoaneBune[indexPersoana].getVarsta() + " - " +
                        "Locul: " + sala[r][c]
                    );
                    indexPersoana++;
                }
            }
        }

        // --- 5. Varsta medie ---
        int sumaVarste = 0;
        for (Persoana p : persoaneBune) {
            sumaVarste += p.getVarsta();
        }
        double varstaMedie = (double) sumaVarste / persoaneBune.length;
        System.out.println("\nVarsta medie a persoanelor din sala: " + varstaMedie);

        // --- 6. Citire persoane margine (doar nume si prenume) ---
        Persoana[] persoaneMargine = new Persoana[25]; // ai 25 in fisierul tau
        Scanner sc2 = new Scanner(new File("src/persoaneMargine.txt"));
        int j = 0;
        while (sc2.hasNext() && j < persoaneMargine.length) {
            String nume = sc2.next();
            String prenume = sc2.next();
            persoaneMargine[j] = new Persoana(nume, prenume);
            j++;
        }
        sc2.close();

        // --- 7. Locuri margine ---
        int[] locuriMargine = {1, 2, 3, 8, 9, 10, 11, 20, 21, 30, 31, 40,
        	    41, 50, 51, 60, 61, 62, 63, 68, 69, 70};

        	indexPersoana = 0;
        	System.out.println("\nPersoanele se aseaza pe locurile de margine (chenar):");

        	for (int loc : locuriMargine) {
        	    if (indexPersoana <22 ) {
        	        System.out.println(
        	            persoaneMargine[indexPersoana].getNume() + " " +
        	            persoaneMargine[indexPersoana].getPrenume() +
        	            " - Locul: " + loc);
        	        indexPersoana++;
        	    }
        	}

    }
}
