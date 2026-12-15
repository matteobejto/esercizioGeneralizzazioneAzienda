public class Operaio extends Dipendente{
    protected float pagaOraria;
    protected int oreServizio;
    public Operaio(String matricola, String cognome, String nome, String indirizzo, int oreServizio, float pagaOraria) {
        super(matricola, cognome, nome, indirizzo);
        this.pagaOraria = pagaOraria;
        this.oreServizio = oreServizio;
    }
    public float getPagaOraria() {
        return pagaOraria;
    }
    public void setPagaOraria(float pagaOraria) {
        this.pagaOraria = pagaOraria;
    }
    public int getOreServizio() {
        return oreServizio;
    }
    public void setOreServizio(int oreServizio) {
        this.oreServizio = oreServizio;
    }
    public float guadagno(){
        return pagaOraria*oreServizio;
    }
    public String toString() {
        return "Operaio| " + super.toString() +"Guadagno: " +guadagno();
    }
}
