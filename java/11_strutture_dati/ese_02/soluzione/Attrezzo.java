/** Rappresenta un attrezzo caricato nello zaino della squadra. */
public class Attrezzo {
    private int codice;
    private String nome;
    private double pesoKg;

    public Attrezzo(int codice, String nome, double pesoKg) {
        setCodice(codice);
        setNome(nome);
        setPesoKg(pesoKg);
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
            throw new IllegalArgumentException("Il nome dell'attrezzo non può essere vuoto.");
        }
        this.nome = nome;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        if (!(pesoKg > 0)) {
            throw new IllegalArgumentException("Il peso deve essere positivo.");
        }
        this.pesoKg = pesoKg;
    }

    @Override
    public String toString() {
        return "Attrezzo " + codice + ": " + nome + " (" + pesoKg + " kg)";
    }
}
