public class InterventoAntincendio extends Intervento {
    private int area;

    public InterventoAntincendio(String codice, String zona, int urgenza, int area)
            throws DatoNonValidoException {
        super(codice, zona, urgenza);
        setArea(area);
    }

    public int getArea() {
        return area;
    }

    public void setArea(int area) throws DatoNonValidoException {
        if (area < 1 || area > 100) {
            throw new DatoNonValidoException("L'area deve essere compresa tra 1 e 100.");
        }
        this.area = area;
    }

    @Override
    public String getTipo() {
        return "Antincendio";
    }

    @Override
    public int calcolaPriorita() {
        return getUrgenza() * 10 + area / 10;
    }

    @Override
    public int calcolaTempoStimato() {
        return 20 + area / 2;
    }
}
