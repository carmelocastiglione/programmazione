public class Ordine {
    private int numero;
    private int numeroTavolo;
    private String nomeCliente;
    private String piatto;
    private int quantita;
    private double prezzo;

    public Ordine(int numero, int numeroTavolo, String nomeCliente,
                  String piatto, int quantita, double prezzo) {
        if (numero <= 0) {
            throw new IllegalArgumentException("Il numero dell'ordine deve essere positivo.");
        }
        if (numeroTavolo <= 0) {
            throw new IllegalArgumentException("Il numero del tavolo deve essere positivo.");
        }
        if (nomeCliente == null || nomeCliente.trim().isEmpty()) {
            throw new IllegalArgumentException("Il nome del cliente non può essere vuoto.");
        }
        if (piatto == null || piatto.trim().isEmpty()) {
            throw new IllegalArgumentException("Il piatto non può essere vuoto.");
        }
        if (quantita <= 0) {
            throw new IllegalArgumentException("La quantità deve essere maggiore di zero.");
        }
        if (prezzo <= 0) {
            throw new IllegalArgumentException("Il prezzo deve essere maggiore di zero.");
        }
        this.numero = numero;
        this.numeroTavolo = numeroTavolo;
        this.nomeCliente = nomeCliente;
        this.piatto = piatto;
        this.quantita = quantita;
        this.prezzo = prezzo;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        if (numero <= 0) {
            throw new IllegalArgumentException("Il numero dell'ordine deve essere positivo.");
        }
        this.numero = numero;
    }

    public int getNumeroTavolo() {
        return numeroTavolo;
    }

    public void setNumeroTavolo(int numeroTavolo) {
        if (numeroTavolo <= 0) {
            throw new IllegalArgumentException("Il numero del tavolo deve essere positivo.");
        }
        this.numeroTavolo = numeroTavolo;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        if (nomeCliente == null || nomeCliente.trim().isEmpty()) {
            throw new IllegalArgumentException("Il nome del cliente non può essere vuoto.");
        }
        this.nomeCliente = nomeCliente;
    }

    public String getPiatto() {
        return piatto;
    }

    public void setPiatto(String piatto) {
        if (piatto == null || piatto.trim().isEmpty()) {
            throw new IllegalArgumentException("Il piatto non può essere vuoto.");
        }
        this.piatto = piatto;
    }

    public int getQuantita() {
        return quantita;
    }

    public void setQuantita(int quantita) {
        if (quantita <= 0) {
            throw new IllegalArgumentException("La quantità deve essere maggiore di zero.");
        }
        this.quantita = quantita;
    }

    public double getPrezzo() {
        return prezzo;
    }

    public void setPrezzo(double prezzo) {
        if (prezzo <= 0) {
            throw new IllegalArgumentException("Il prezzo deve essere maggiore di zero.");
        }
        this.prezzo = prezzo;
    }

    public double calcolaTotale() {
        return quantita * prezzo;
    }

    @Override
    public String toString() {
        return "Ordine n. " + numero
                + " | Tavolo " + numeroTavolo
                + " | Cliente: " + nomeCliente
                + " | Piatto: " + piatto
                + " | Quantità: " + quantita
                + " | Prezzo unitario: " + String.format("%.2f", prezzo)
                + " | Totale: " + String.format("%.2f", calcolaTotale());
    }
}
