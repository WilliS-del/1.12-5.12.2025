package h3;

public class H3_main {

    public static void main(String[] args) {

        Mensch m = new Mensch();

        // Beispielwerte setzen
        m.setName("Elsa");
        m.setGebJahr(2010);
        m.setAlter();   // berechnet das Alter basierend auf 2025

        // Ausgabe
        System.out.println("Name: " + m.getName());
        System.out.println("Geburtsjahr: " + m.getGebJahr());
        System.out.println("Alter: " + m.getAlter()); // sollte 15 sein
    }
}
