package h3;

public class Mensch {

    // öffentliche, nicht-statische Attribute
    public String name;
    public int gebJahr;
    public int alter;

    // setzt den Namen
    public void setName(String name) {
        this.name = name;
    }

    // setzt das Geburtsjahr
    public void setGebJahr(int jahr) {
        this.gebJahr = jahr;
    }

    // berechnet das Alter aus dem Geburtsjahr (Jahr 2025)
    public void setAlter() {
        this.alter = 2025 - this.gebJahr;
    }

    // Getter-Methoden
    public String getName() {
        return this.name;
    }

    public int getGebJahr() {
        return this.gebJahr;
    }

    public int getAlter() {
        return this.alter;
    }
}
