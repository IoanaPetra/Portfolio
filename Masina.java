package lab7;
import java.util.ArrayList;
import java.util.Scanner;
public class Masina {
		public String marca;
		private String culoare;
		private int AnFabricatie;
		
		public Masina(String marca, String culoare) {
			this.marca=marca;
			this.culoare=culoare;
		}
		public String getCuloare() {
			return culoare;
		} 
		public void setCuloare (String c) {
			this.culoare=c;
		}
		public void setAnFabricatie(int An) {
			this.AnFabricatie= An;
		}
		public int getAnFabricatie() {
			return AnFabricatie;
		}
		public String toString() {
			return marca + " " + culoare + " " + AnFabricatie;
		}
		public Masina(String marca, String culoare, int AnFabricatie) {
			this.marca=marca;
			this.culoare= culoare;
			this.AnFabricatie=AnFabricatie;
		}
		public Masina(Masina nr) {
			this.marca=nr.marca;
			this.culoare= nr.culoare;
			this.AnFabricatie= nr.AnFabricatie;
		}
		public Masina() {
		
		}
			
}
