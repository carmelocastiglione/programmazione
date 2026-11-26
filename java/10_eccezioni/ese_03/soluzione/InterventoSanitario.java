public class InterventoSanitario extends Intervento {
    private int persone;

    public InterventoSanitario(String codice, String zona, int urgenza, int persone)
            throws DatoNonValidoException {
        super(codice, zona, urgenza);
        setPersone(persone);
    }

    public int getPersone() {
        return persone;
    }

    public void setPersone(int persone) throws DatoNonValidoException {
        if (persone < 1 || persone > 10) {
            throw new DatoNonValidoException("Le persone devono essere comprese tra 1 e 10.");
        }
        this.persone = persone;
    }

    @Override
    public String getTipo() {
        return "Sanitario";
    }

    @Override
    public int calcolaPriorita() {
        return getUrgenza() * 10 + persone * 2;
    }

    @Override
    public int calcolaTempoStimato() {
        return 20 + persone * 5;
    }
}
