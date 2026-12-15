 public class Specializzato extends Operaio {
    private float indennita;
    public Specializzato(String matricola, String cognome, String nome, String indirizzo, int oreServizio,float pagaOraria, float indennita) {
        super(matricola, cognome, nome, indirizzo, oreServizio, pagaOraria);
        this.indennita = indennita;
    }
    public float getIndennita() {
        return indennita;
    }
    public void setIndennita(float indennita) {
        this.indennita = indennita;
    }
    
    @Override
    public float guadagno(){
        return super.guadagno() + indennita;
    }

    public String toString(){
        return "Specializzato "+ super.toString();
    }
    
}
