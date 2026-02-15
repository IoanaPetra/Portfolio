package AcasaJavaLab;
import java.util.Scanner;
public class Persoana {
	
	private String nume;
    private String prenume;
    private String cnp;
    private int varsta;
    
    public Persoana(String nume, String prenume, String cnp, int varsta) {
        this.nume = nume;
        this.prenume = prenume;
        this.cnp = cnp;
        this.varsta= varsta;
    }
    
 // Constructor doar cu nume si prenume (pentru margine)
    public Persoana(String nume, String prenume) {
        this.nume = nume;
        this.prenume = prenume;
        this.cnp = "";
        this.varsta = 0;
    }
    
    public int getVarsta() {
		return varsta;
	}
    public void setVarsta(int varsta) {
    		this.varsta=varsta;
    }
	public String getNume() {
        return nume;
    }
    public void setNume(String nume) {
        this.nume = nume;
    }
    public String getPrenume() {
        return prenume;
    }

    public void setPrenume(String prenume) {
        this.prenume = prenume;
    }

    public String getCnp() {
        return cnp;
    }

    public void setCnp(String cnp) {
        this.cnp = cnp;
    }
    @Override
    public String toString() {
        return nume + " " + prenume + " - CNP: " + cnp;
    }
    
}
