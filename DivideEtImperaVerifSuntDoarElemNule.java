package Acasa;
import java.util.Scanner;
public class DivideEtImperaVerifSuntDoarElemNule {
	static int[] x;

    public static boolean toateNenule(int p, int u) {
        if (p > u) {
            return true;
        }
        if (p == u) {
            return x[p] != 0;
        }

        int m = (p + u) / 2;

        return toateNenule(p, m)
            && toateNenule(m + 1, u);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("n= ");
        int n = sc.nextInt();
        x = new int[n];

        for (int i = 0; i < n; i++) {
            x[i] = sc.nextInt();
        }

        if (toateNenule(0, n - 1))
            System.out.println("Sirul contine doar elemente nenule");
        else
            System.out.println("Sirul contine elemente nule");
    }

}
