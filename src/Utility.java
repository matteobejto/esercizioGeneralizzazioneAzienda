import java.io.*;
public class Utility {   
    //attributi
    private static BufferedReader reader = new BufferedReader(new InputStreamReader (System.in));

    //costruttore vuoto
    public Utility() {
        
    }

    //leggiIntero
    public static int leggiIntero(String messaggio)  {
        int numero = 0;
        boolean valido = false;
        do {
            System.out.print(messaggio);
            try {
                numero = Integer.parseInt(reader.readLine().trim());
                valido = true;
            } 
            catch (NumberFormatException e) {
                System.out.println("Errore: inserisci un intero.");
            } 
            catch (IOException e) {
                System.out.println("Errore: " + e.getMessage());
            }
        } while (!valido);
        return numero;
    }

    //leggiDouble
    public static double leggiDouble(String messaggio) {
        double numero = 0;
        boolean valido = false;
        do {
            System.out.print(messaggio);
            try {
                numero = Double.parseDouble(reader.readLine().trim());
                valido = true;
            } 
            catch (NumberFormatException e) {
                System.out.println("Errore: inserisci un intero.");
            } 
            catch (IOException e) {
                System.out.println("Errore: " + e.getMessage());
            }
        } while (!valido);
        return numero;
    }

    //leggi float
    public static float leggiFloat(String messaggio) {
        float numero = 0;
        boolean valido = false;
        do {
            System.out.print(messaggio);
            try {
                numero = Float.parseFloat(reader.readLine().trim());
                valido = true;
            } 
            catch (NumberFormatException e) {
                System.out.println("Errore: inserisci un intero.");
            } 
            catch (IOException e) {
                System.out.println("Errore: " + e.getMessage());
            }
        } while (!valido);
        return numero;
    }

    //leggi String
    public static String leggiString(String messaggio) {
        String numero = null;
        boolean valido = false;
        do {
            System.out.print(messaggio);
            try {
                numero = reader.readLine().trim();
                valido = true;
            } 
            catch (NumberFormatException e)  {
                System.out.println("Errore: inserisci un intero.");
            } 
            catch (IOException e) {
                System.out.println("Errore: " + e.getMessage());
            }
        } while (!valido);
        return numero;
    }

    //mostraMenu
    public static int mostraMenu(String titolo, String voceZero, String[] opzioni) {
        System.out.println("\n===========================================");
        System.out.println(" " + titolo.toUpperCase());
        System.out.println("===========================================");
        for (int i = 0; i < opzioni.length; i++) {
            System.out.println((i + 1) + ". " + opzioni[i]);
        }
        System.out.println("0. " + voceZero);
        System.out.println("===========================================");
        //return leggiInteroRange("Scegli un'opzione: ", 0, opzioni.length);
        return leggiIntero("Scegli un'opzione: ");
    }
}
