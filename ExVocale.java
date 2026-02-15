package AcasaJavaLab;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
public class ExVocale {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Character[] vocale = {'a', 'e', 'i', 'o', 'u'};
        List<Character> listVocale = Arrays.asList(vocale);

        char[] v = new char[5];

        for (int i = 0; i < 5; i++) {
            System.out.println("Litera " + (i + 1) + ":");
            char c;
            do {
                c = sc.nextLine().charAt(0);
                if (!listVocale.contains(c)) {
                    System.out.println("Nu e vocala, mai incearca:");
                }
            } while (!listVocale.contains(c));
            v[i] = c;
        }

        System.out.println("Vectorul de vocale este:");
        for (int i = 0; i < 5; i++) {
            System.out.print(v[i] + " ");
        }

        sc.close();
    }
}
