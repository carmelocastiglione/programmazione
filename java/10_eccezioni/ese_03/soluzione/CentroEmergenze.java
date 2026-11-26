public class CentroEmergenze {
    private static final int CAPACITA = 20;

    private String nome;
    private Intervento[] interventi;
    private int numeroInterventi;

    public CentroEmergenze(String nome) {
        this.nome = nome;
        interventi = new Intervento[CAPACITA];
        numeroInterventi = 0;
    }

    public String getNome() {
        return nome;
    }

    public int getNumeroInterventi() {
        return numeroInterventi;
    }

    public Intervento[] getInterventi() {
        Intervento[] copia = new Intervento[numeroInterventi];
        for (int i = 0; i < numeroInterventi; i++) {
            copia[i] = interventi[i];
        }
        return copia;
    }

    public void aggiungiIntervento(Intervento intervento)
            throws DatoNonValidoException, CodiceDuplicatoException, CentroPienoException {
        if (intervento == null) {
            throw new DatoNonValidoException("L'intervento non puo essere null.");
        }
        for (int i = 0; i < numeroInterventi; i++) {
            if (interventi[i].getCodice().equals(intervento.getCodice())) {
                throw new CodiceDuplicatoException("Codice gia presente: " + intervento.getCodice());
            }
        }
        if (numeroInterventi == interventi.length) {
            throw new CentroPienoException("Il centro ha raggiunto la capacita massima.");
        }
        interventi[numeroInterventi] = intervento;
        numeroInterventi++;
    }

    public Intervento cercaIntervento(String codice) throws InterventoNonTrovatoException {
        for (int i = 0; i < numeroInterventi; i++) {
            if (interventi[i].getCodice().equals(codice)) {
                return interventi[i];
            }
        }
        throw new InterventoNonTrovatoException("Intervento non trovato: " + codice);
    }

    public void rimuoviIntervento(String codice) throws InterventoNonTrovatoException {
        for (int i = 0; i < numeroInterventi; i++) {
            if (interventi[i].getCodice().equals(codice)) {
                for (int j = i; j < numeroInterventi - 1; j++) {
                    interventi[j] = interventi[j + 1];
                }
                numeroInterventi--;
                interventi[numeroInterventi] = null;
                return;
            }
        }
        throw new InterventoNonTrovatoException("Intervento non trovato: " + codice);
    }

    public Intervento getInterventoPiuUrgente() throws InterventoNonTrovatoException {
        if (numeroInterventi == 0) {
            throw new InterventoNonTrovatoException("Il centro non contiene interventi.");
        }
        Intervento piuUrgente = interventi[0];
        for (int i = 1; i < numeroInterventi; i++) {
            if (interventi[i].calcolaPriorita() > piuUrgente.calcolaPriorita()) {
                piuUrgente = interventi[i];
            }
        }
        return piuUrgente;
    }

    public double calcolaTempoMedio() throws InterventoNonTrovatoException {
        if (numeroInterventi == 0) {
            throw new InterventoNonTrovatoException("Il centro non contiene interventi.");
        }
        double somma = 0;
        for (int i = 0; i < numeroInterventi; i++) {
            somma += interventi[i].calcolaTempoStimato();
        }
        return somma / numeroInterventi;
    }

    public int contaPerTipo(String tipo) {
        int conteggio = 0;
        for (int i = 0; i < numeroInterventi; i++) {
            if (interventi[i].getTipo().equals(tipo)) {
                conteggio++;
            }
        }
        return conteggio;
    }

    @Override
    public String toString() {
        return "Centro: " + nome + ", Interventi totali: " + numeroInterventi;
    }
}
