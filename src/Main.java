
/**
 * Classe principale dell'applicazione.
 * Punto di partenza standard.
 *
 * @author Matteo Bejto
 * @version 1.0
 */
public class Main {

    public static void main(String[] args) {
        String nome = Utility.leggiString("Inserisci il nome dell' azienda: ");
        int numDipendenti = Utility.leggiIntero("Quanti dipendenti vuoi inserire: ");
        Azienda azienda = new Azienda(numDipendenti, nome);
        String[] vettoreMenu = {"Assumi dipendente", "Vedi dipendenti", "Gestione Stipendenti", "Cerca dipendente"};
        int scelta;
        while((scelta = Utility.mostraMenu(("Azienda "+ nome),"Esci", vettoreMenu)) !=0) {
            switch (scelta){
                case 1:
                    azienda=scelta1(azienda);
                    break;
                case 2:
                    azienda=scelta2(azienda);
                    break;
                case 3:
                    azienda=scelta3(azienda);
                    break;
                case 4:
                    azienda=scelta4(azienda);
                    break;
                default:
                    System.out.println("Inserisci una scelta valida");
                    break;
            }
        }
        System.out.println("Uscita dal programma");
    }
    public static Azienda scelta1(Azienda temp){
        String[] menu = {"Dirigente", "Operaio", "Operaio Specializzato", "Rappresentante"};
        int scelta;
        while ((scelta = Utility.mostraMenu("Che tipo di dipendente vuoi assumere", "Nessuno", menu)) !=0){
            switch (scelta){
                case 1:
                    String matricola = Utility.leggiString("Inserisci la matricola: ");
                    String nome = Utility.leggiString("Inserisci il nome: ");
                    String cognome = Utility.leggiString("Inserisci il cognome: ");
                    String indirizzo = Utility.leggiString("Inserisci l' indirizzo: ");
                    float stipendio = Utility.leggiFloat("Inserisci lo stipendio: ");
                    Dirigente a = new Dirigente(matricola, cognome, nome, indirizzo, stipendio);
                    temp.assumi(a);
                    break;
                case 2:
                    String matricola2 = Utility.leggiString("Inserisci la matricola: ");
                    String nome2 = Utility.leggiString("Inserisci il nome: ");
                    String cognome2 = Utility.leggiString("Inserisci il cognome: ");
                    String indirizzo2 = Utility.leggiString("Inserisci l' indirizzo: ");
                    float pagaOraria = Utility.leggiFloat("Inserisci la paga oraria: ");
                    int oreServizio = Utility.leggiIntero("Inserisci le ore di servizio: ");
                    Operaio b = new Operaio( matricola2,  cognome2,  nome2,  indirizzo2,  oreServizio,  pagaOraria);
                    temp.assumi(b);
                    break;
                case 3:
                    String matricola3 = Utility.leggiString("Inserisci la matricola: ");
                    String nome3 = Utility.leggiString("Inserisci il nome: ");
                    String cognome3 = Utility.leggiString("Inserisci il cognome: ");
                    String indirizzo3 = Utility.leggiString("Inserisci l' indirizzo: ");
                    float pagaOraria2 = Utility.leggiFloat("Inserisci la paga oraria: ");
                    int oreServizio2 = Utility.leggiIntero("Inserisci le ore di servizio: ");
                    float indennita = Utility.leggiFloat("Inserisci l' indennita: ");
                    Specializzato c = new Specializzato(matricola3, cognome3, cognome3, indirizzo3, oreServizio2, pagaOraria2, indennita);
                    temp.assumi(c);
                    break;
                case 4:
                    String matricola4 = Utility.leggiString("Inserisci la matricola: ");
                    String nome4 = Utility.leggiString("Inserisci il nome: ");
                    String cognome4 = Utility.leggiString("Inserisci il cognome: ");
                    String indirizzo4 = Utility.leggiString("Inserisci l' indirizzo: ");
                    float salario = Utility.leggiFloat("Inserisci il salario: ");
                    float commisioneSingola = Utility.leggiFloat("Inserisci la commisione singola: ");
                    int numeroCommisioni = Utility.leggiIntero("Inserisci il numero di commisioni: ");
                    Rappresentante d = new Rappresentante(matricola4, cognome4, cognome4, indirizzo4, salario, commisioneSingola, numeroCommisioni);
                    temp.assumi(d);
                    break;
                default:
                    System.out.println("Inserisci una scelta valida!");
                    break;
            }
        }
        return temp;
    }
    public static Azienda scelta2(Azienda temp){
        temp.visualizzaDipendenti();
        return temp;
    }
    public static Azienda scelta3(Azienda temp){
        temp.stampaStipendiPerCategoria();
        return temp;
    }
    public static Azienda scelta4(Azienda temp) {
        String matricola = Utility.leggiString("Inserisci la matricola del dipendente da cercare: ");
        Specializzato cerca = new Specializzato(matricola, "", "", "", 0, 0, 0);
        int indx = temp.ricerca(cerca);
        if (indx != -1) {
            System.out.println("Dipendente trovato in posizione " + indx + ":");
            System.out.println(temp.getDipendenti()[indx].toString());
        } else {
            System.out.println("Nessun dipendente trovato con matricola: " + matricola);
        }
        return temp;
    }
}
