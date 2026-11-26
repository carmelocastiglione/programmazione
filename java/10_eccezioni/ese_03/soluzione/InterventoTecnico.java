public class InterventoTecnico extends Intervento {
    private int livelloGuasto;

    public InterventoTecnico(String codice, String zona, int urgenza, int livelloGuasto)
            throws DatoNonValidoException {
        super(codice, zona, urgenza);
        setLivelloGuasto(livelloGuasto);
    }

    public int getLivelloGuasto() {
        return livelloGuasto;
    }

    public void setLivelloGuasto(int livelloGuasto) throws DatoNonValidoException {
        if (livelloGuasto < 1 || livelloGuasto > 3) {
            throw new DatoNonValidoException("Il livello del guasto deve essere compreso tra 1 e 3.");
        }
        this.livelloGuasto = livelloGuasto;
    }

    @Override
    public String getTipo() {
        return "Tecnico";
    }

    @Override
    public int calcolaPriorita() {
        return getUrgenza() * 10 + livelloGuasto * 3;
    }

    @Override
    public int calcolaTempoStimato() {
        return 10 + livelloGuasto * 20;
    }
}
