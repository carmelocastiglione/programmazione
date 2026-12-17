/** Rappresenta un membro della squadra speleologica. */
public class Esploratore {
    private int codice;
    private String nome;

    public Esploratore(int codice, String nome) {
        setCodice(codice);
        setNome(nome);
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
            throw new IllegalArgumentException("Il nome dell'esploratore non può essere vuoto.");
        }
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "Esploratore " + codice + ": " + nome;
    }
}
