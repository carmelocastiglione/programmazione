/** Contratto per un intervento di cui si puo stimare la durata. */
public interface Stimabile {
    /** Restituisce la durata stimata in minuti, calcolata sui dati correnti dell'intervento. */
    int calcolaTempoStimato();
}
