public abstract class Intervento implements Stimabile {
    private String codice;
    private String zona;
    private int urgenza;

    public Intervento(String codice, String zona, int urgenza) throws DatoNonValidoException {
        if (codice == null || codice.trim().isEmpty()) {
            throw new DatoNonValidoException("Il codice non puo essere vuoto.");
        }
        if (zona == null || zona.trim().isEmpty()) {
            throw new DatoNonValidoException("La zona non puo essere vuota.");
        }
        this.codice = codice;
        this.zona = zona;
        setUrgenza(urgenza);
    }

    public String getCodice() {
        return codice;
    }

    public String getZona() {
        return zona;
    }

    public int getUrgenza() {
        return urgenza;
    }

    public void setUrgenza(int urgenza) throws DatoNonValidoException {
        if (urgenza < 1 || urgenza > 5) {
            throw new DatoNonValidoException("L'urgenza deve essere compresa tra 1 e 5.");
        }
        this.urgenza = urgenza;
    }

    public abstract String getTipo();

    public abstract int calcolaPriorita();

    public abstract int calcolaTempoStimato();

    @Override
    public String toString() {
        return "Tipo: " + getTipo() + ", codice: " + codice + ", zona: " + zona
                + ", urgenza: " + urgenza + ", priorita: " + calcolaPriorita()
                + ", tempo stimato: " + calcolaTempoStimato() + " minuti";
    }
}
