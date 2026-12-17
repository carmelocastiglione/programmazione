/** Rappresenta un tratto del percorso speleologico. */
public class Tratta {
    private int codice;
    private String nome;
    private double lunghezzaMetri;

    public Tratta(int codice, String nome, double lunghezzaMetri) {
        setCodice(codice);
        setNome(nome);
        setLunghezzaMetri(lunghezzaMetri);
    }

    public int getCodice() {
        return codice;
    }

    public void setCodice(int codice) {
        if (codice <= 0) {
            throw new IllegalArgumentException("Il codice deve essere positivo.");
        }
        this.codice = codice;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Il nome della tratta non può essere vuoto.");
        }
        this.nome = nome;
    }

    public double getLunghezzaMetri() {
        return lunghezzaMetri;
    }

    public void setLunghezzaMetri(double lunghezzaMetri) {
        if (!(lunghezzaMetri > 0)) {
            throw new IllegalArgumentException("La lunghezza deve essere positiva.");
        }
        this.lunghezzaMetri = lunghezzaMetri;
    }

    @Override
    public String toString() {
        return "Tratta " + codice + ": " + nome + " (" + lunghezzaMetri + " m)";
    }
}
