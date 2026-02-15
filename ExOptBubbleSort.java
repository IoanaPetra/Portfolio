package AcasaJavaLab;
import java.util.Scanner;
public class ExOptBubbleSort {
	
	    public static void main(String[] args) {

	       Scanner sc = new Scanner(System.in);

	      //  int[] v = new int[5];

	    //    for (int i = 0; i < 5; i++) {
	    //        System.out.print("v[" + i + "] = ");
	  //          v[i] = sc.nextInt();
	    //    }

	  //      for (int i = 0; i < 4; i++) {
	 //          for( int j= 0; j<4-i; j++)
	  //              if (v[j] > v[j+1]) {
//	                    int aux = v[j];
	//                    v[j] = v[j+1];
	//                    v[j+1] = aux;
	//                }
	            
//	        }

	      //  System.out.println("Vector sortat:");
	    //    for (int i = 0; i < 5; i++) {
	  //          System.out.print(v[i] + " ");
	//        }
//
//	        sc.close();
	//    }
//	}
	       

	               int[] v = new int[5];
	               boolean schimbat;

	               for (int i = 0; i < 5; i++) {
	                   System.out.print("v[" + i + "] = ");
	                   v[i] = sc.nextInt();
	               }

	               do {
	                   schimbat = false;

	                   for (int i = 0; i < 4; i++) {
	                       if (v[i] > v[i + 1]) {
	                           int aux = v[i];
	                           v[i] = v[i + 1];
	                           v[i + 1] = aux;
	                           schimbat = true;
	                       }
	                   }
	               } while (schimbat);

	               System.out.println("Vector sortat:");
	               for (int i = 0; i < 5; i++) {
	                   System.out.print(v[i] + " ");
	               }

	               sc.close();
	           }
	       }
