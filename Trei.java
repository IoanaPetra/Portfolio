package JavaCurs;
import java.util.Scanner;
public class Trei {
	public static void main(String[] args) {

        int[] prime = new int[200];
        int numarulCurent = 2;
        int gasite = 0;

        while (gasite < 200) {
            if (estePrim(numarulCurent)) {
                prime[gasite] = numarulCurent;
                gasite++;
            }
            numarulCurent++;
        }
        System.out.println("Tabelul primelor 200 de numere prime:");
        System.out.println("-------------------------------------");

        for (int i = 0; i < 200; i++) {
            System.out.print(prime[i] + "\t");
            
            if ((i + 1) % 10 == 0) {
                System.out.println();
            }
        }
    }
    public static boolean estePrim(int n) {
        if (n < 2) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;

        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}
