package h1;

public class H1_main {
    public static void main(String[] args) {
        Zahl z = new Zahl();

        // Beispiel 1
        z.num = -16;
        z.setEven();
        z.setPositive();
        z.setSmall();
        System.out.println("num=" + z.num + " -> even=" + z.even + ", positive=" + z.positive + ", small=" + z.small);
        // Erwartung: even=true, positive=false, small=true

        // Beispiel 2
        z.num = 0;
        z.setEven();
        z.setPositive();
        z.setSmall();
        System.out.println("num=" + z.num + " -> even=" + z.even + ", positive=" + z.positive + ", small=" + z.small);
        // Erwartung: even=true, positive=false, small=true

        // Beispiel 3
        z.num = 80;
        z.setEven();
        z.setPositive();
        z.setSmall();
        System.out.println("num=" + z.num + " -> even=" + z.even + ", positive=" + z.positive + ", small=" + z.small);
        // Erwartung: even=true, positive=true, small=true

        // Beispiel 4
        z.num = 150;
        z.setEven();
        z.setPositive();
        z.setSmall();
        System.out.println("num=" + z.num + " -> even=" + z.even + ", positive=" + z.positive + ", small=" + z.small);
        // Erwartung: even=true (150 gerade), positive=true, small=false
    }
}
