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

    public void assumi(Dipendente d){
        if (this.contatore >=this.dipendenti.length) {
           System.out.println("Vettore Pieno!");
        }
        else {
            boolean stato = false;
            for (int i = 0; i< this.contatore; ++i){
                if (d.getMatricola().equalsIgnoreCase(dipendenti[i].matricola)){
                    stato = true;
                }
            }
            if (stato == true){
                System.out.println("Il dipendente esiste gia!");
            }
            else {
                dipendenti[this.contatore] = d;
                ++this.contatore;
            }
            
        }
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
    public void visualizzaDipendenti(){
        for(int i = 0; i<this.contatore; ++i) {
            System.out.println(dipendenti[i].toString());
        }
    }
    public float stipendiTotali(){
        float sum = 0;
        for (int i = 0; i<this.contatore; ++i) {
            sum+=dipendenti[i].guadagno();
        }
        return sum;
    }
    public void stampaStipendiPerCategoria() {
        System.out.println("=======Dirigenti=======");
        for (int i = 0; i<this.contatore; ++i){
            if(dipendenti[i] instanceof Dirigente){
                System.out.println(dipendenti[i].toString());
                System.out.print("\n");
            }
        }
        System.out.println("=======Rappresentanti=======");
        for (int i = 0; i<this.contatore; ++i){
            if(dipendenti[i] instanceof Rappresentante){
                System.out.println(dipendenti[i].toString());
                System.out.print("\n");
            }
        }
        System.out.println("=======Operai=======");
        for (int i = 0; i<this.contatore; ++i){
            if(dipendenti[i] instanceof Operaio){
                System.out.println(dipendenti[i].toString());
                System.out.print("\n");
            }
        }
        System.out.println("=======Operai Specializzati=======");
        for (int i = 0; i<this.contatore; ++i){
            if(dipendenti[i] instanceof Specializzato){
                System.out.println(dipendenti[i].toString());
                System.out.print("\n");
            }
        }
    }
}