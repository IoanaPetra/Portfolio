package Acasa;
import java.util.Scanner;
public class GreedyRucsac {
	
	
	static int c[];
    static int g[];
    static int ob[];
    
    public static void quicksort(int p,int u){
        if(p<u){
            int mij = partitionare(p,u);
            quicksort(p, mij-1);
            quicksort(mij+1, u);
        }
    }
    public static int partitionare(int p,int u){
        double piv = c[u]/g[u];
        int i = p;
        for(int j=p;j<u;j++){
            if((double)c[j]/g[j]>piv){
                int aux = c[i];
                c[i] = c[j];
                c[j] = aux;
                aux = g[i];
                g[i] = g[j];
                g[j] = aux;
                aux = ob[i];
                ob[i] = ob[j];
                ob[j] = aux;
                i++;
            }
        }
            int aux = c[i];
            c[i] = c[u];
            c[u] = aux;
             aux= g[i];
            g[i] = g[u];
            g[u] = aux;
            aux = ob[i];
            ob[i] = ob[u];
            ob[u] = aux;

            return i;
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduceti greutate ghiozdanului:");
        int gr = sc.nextInt();
        System.out.println("Introduceti nr. de obiecte:");
        int n = sc.nextInt();
        c = new int[n];
        g = new int[n];
        ob = new int[n];
        for(int i=0;i<n;i++){
            ob[i] = i;
            System.out.print("castigul obiectului " +i+" :");
            c[i] = sc.nextInt();
            System.out.print("greutatea obiectului " +i+" :");
            g[i] = sc.nextInt();
        }
        quicksort(0,n-1);
        int castig = 0;
        int i = 0;
        while(gr>0 && i<n){
            if(g[i]<gr){
                gr = gr-g[i];
                castig = castig + c[i];
                i++;
            }
            else{
                castig = castig + gr/g[i]*c[i];
                gr = 0;
            }
        }
        System.out.println(castig);


    }
}
