package Acasa;
import java.util.Scanner;
public class BBBBBBBBBBBBBB {
	
	
	

	static int[]c;
    static int[]v;

    public static void mergesort(int p, int u){
        if(p<u){
            int mij = (p+u)/2;
            mergesort(p, mij);
            mergesort(mij+1, u);
            merge(p,mij,u);
        }
    }
    public static void merge(int p,int mij, int u){
        int i = p;
        int j = mij+1;
        int k = 0;
        while(i<=mij && j<=u){
            if(v[i]<v[j])c[k++] = v[i++];
            else c[k++] = v[j++];
        }
        for(int l=i;l<=mij;l++)c[k++] = v[l];
        for(int m=j;m<=u;m++)c[k++] = v[m];
        for(int n=0;n<k;n++)v[p+n] = c[n];
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        v = new int [n];
        c = new int[n];
        for(int i=0;i<n;i++)v[i] = sc.nextInt();
        mergesort(0, n-1);
         for(int i=0;i<n;i++)System.out.print(v[i]+" ");
    }}