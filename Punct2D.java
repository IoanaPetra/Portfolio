package AcasaJavaLab;

public class Punct2D {
	
	    private int x;
	    private int y;
	    private String culoare;

	    // Constructor cu 2 parametri
	    public Punct2D(int x, int y) {
	        this.x = x;
	        this.y = y;
	        this.culoare = "necunoscuta";
	    }

	    // Constructor cu 3 parametri
	    public Punct2D(int x, int y, String culoare) {
	        this.x = x;
	        this.y = y;
	        this.culoare = culoare;
	    }

	    // Get-eri
	    public int getX() {
	        return x;
	    }

	    public int getY() {
	        return y;
	    }

	    public String getCuloare() {
	        return culoare;
	    }

	    // Set-eri
	    public void setX(int x) {
	        this.x = x;
	    }

	    public void setY(int y) {
	        this.y = y;
	    }

	    public void setCuloare(String culoare) {
	        this.culoare = culoare;
	    }

	    // toString
	    
	    public String toString() {
	        return "Punct2D [x=" + x + ", y=" + y + ", culoare=" + culoare + "]";
	    }

	    // Metodă pentru calculul distanței față de un punct (x, y)
	    public double distantaFataDe(int x, int y) {
	        return Math.sqrt(Math.pow(this.x - x, 2) + Math.pow(this.y - y, 2));
	    }
	

}
