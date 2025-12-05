package h1;

public class Zahl {
    // öffentliche, nicht-statische Attribute
    public boolean even;
    public boolean small;
    public boolean positive;
    public int num;

    // setzt even auf true genau dann, wenn num gerade ist (Betrag irrelevant)
    public void setEven() {
        this.even = (this.num % 2 == 0);
    }

    // setzt small auf true genau dann, wenn num echt kleiner als 100 ist
    public void setSmall() {
        this.small = (this.num < 100);
    }

    // setzt positive auf true genau dann, wenn num echt > 0 ist
    public void setPositive() {
        this.positive = (this.num > 0);
    }
}
