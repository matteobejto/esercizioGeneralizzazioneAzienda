public class Rappresentante extends Dipendente {
    private float salario;
    private float commisioneSingola;
    private int numeroCommisioni;

    public Rappresentante(String matricola, String cognome, String nome, String indirizzo, float salario,float commisioneSingola, int numeroCommisioni) {
        super(matricola, cognome, nome, indirizzo);
        this.salario = salario;
        this.commisioneSingola = commisioneSingola;
        this.numeroCommisioni = numeroCommisioni;
    }

    public float getSalario() {
        return salario;
    }

    public void setSalario(float salario) {
        this.salario = salario;
    }

    public float getCommisioneSingola() {
        return commisioneSingola;
    }

    public void setCommisioneSingola(float commisioneSingola) {
        this.commisioneSingola = commisioneSingola;
    }

    public int getNumeroCommisioni() {
        return numeroCommisioni;
    }

    public void setNumeroCommisioni(int numeroCommisioni) {
        this.numeroCommisioni = numeroCommisioni;
    }
    public float guadagno(){
        return commisioneSingola*numeroCommisioni + salario;
    }
    public String toString(){
        return "Rappresentante| " +super.toString() +" Guadagno: "+ this.guadagno();
    }
}
