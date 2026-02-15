package lab7;
import java.util.ArrayList;
import java.util.Scanner;
public class TestMasina {
		public static void main (String[] args) {
			Masina nr1=new Masina();
			nr1.marca="Dacia";
			System.out.println(nr1.marca);
			nr1.setCuloare("rosu");
			nr1.setAnFabricatie(2025);
			System.out.println(nr1.marca +" "+ nr1.getCuloare()+" "+nr1.getAnFabricatie());
			
			Masina nr2=new Masina();
			nr2.marca="BMW";
			nr2.setCuloare("gri");
			nr2.setAnFabricatie(2024);
			System.out.println(nr2);
			
			Masina nr3=new Masina("Ford", "alb", 2023);
			System.out.println(nr3);
			Masina nr4= new Masina(nr3);
			System.out.println(nr4);
			
			if(nr3==nr4)
				System.out.println("Egale");
			else
				System.out.println("nu sunt egale");
			Masina nr5=nr4;
			System.out.println(nr5);
			
			if(nr4==nr5)
				System.out.println("egale");
			else 
				System.out.println("Nu sunt egale");
			
			nr4.setCuloare("roz");
			nr5.setAnFabricatie(2000);
			System.out.println(nr4);
			
			Masina[] v1=new Masina[5];
			v1[0]=nr1; v1[1]=nr2; v1[2]=nr3; v1[3]=nr4;	v1[4]=nr5;
			ArrayList<Masina> v2=new ArrayList <Masina>();
			v2.add(nr1); v2.add(nr2); v2.add(nr3); v2.add(nr4); v2.add(nr5);
			System.out.println(v2);
			System.out.println(v1);
			
			Masina max=new Masina("","",0);
			for(Masina nr:v2) {
				if(nr.getAnFabricatie()>max.getAnFabricatie())
					max=nr;
			}
			System.out.println(max);
		}
}
