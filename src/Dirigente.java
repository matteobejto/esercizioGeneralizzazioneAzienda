public class Dirigente extends Dipendente {
    private float stipendio;

    public Dirigente(String matricola, String cognome, String nome, String indirizzo, float stipendio) {
        super(matricola, cognome, nome, indirizzo);
        this.stipendio = stipendio;
    }

    public float getStipendio() {
        return stipendio;
    }

    public void setStipendio(float stipendio) {
        this.stipendio = stipendio;
    }
    public float guadagno(){
        return this.stipendio;
    }
    
    public String toString(){
        return "Rappresentante| " +super.toString() + "Stipendio: " +this.getStipendio();
    }
}
