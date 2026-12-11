public class Azienda {
    private String denominazione;
    private Dipendente[] dipendenti;
    private int numDipendenti;
    private int contatore;
    public Azienda(int numDipendenti, String denominazione){
        this.denominazione = denominazione;
        if (numDipendenti > 100) {
            this.dipendenti = new Dipendente[100];
        }
        else {
            this.dipendenti = new Dipendente[numDipendenti];
        }
        this.contatore = 0;
    }
    public int ricerca(Dipendente d){
        for (int i = 0; i<this.contatore; ++i) {
            if (dipendenti[i] == d){
                return i;
            }
        }
        return -1;
    }
    public int ricerca(String matricola) {
        for (int i = 0; i<this.contatore; ++i) {
            if (dipendenti[i].getMatricola().equalsIgnoreCase(matricola)) {
                return i;
            }
        }
        return -1;
    }
    public void stampaStipendiPerCategoria(){
        for(int i = 0; i<this.contatore; ++i) {
            System.out.println(dipendenti[i].toString());
        }
    }
    public String getDenominazione() {
        return denominazione;
    }
    public void setDenominazione(String denominazione) {
        this.denominazione = denominazione;
    }
    public Dipendente[] getDipendenti() {
        return dipendenti;
    }
    public void setDipendenti(Dipendente[] dipendenti) {
        this.dipendenti = dipendenti;
    }
    public int getNumDipendenti() {
        return numDipendenti;
    }
    public void setNumDipendenti(int numDipendenti) {
        this.numDipendenti = numDipendenti;
    }
    public int getContatore() {
        return contatore;
    }
    public void setContatore(int contatore) {
        this.contatore = contatore;
    }
}